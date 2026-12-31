package com.aryan.banking.service;

import com.aryan.banking.dto.*;
import com.aryan.banking.exception.InsufficientBalanceException;
import com.aryan.banking.exception.ResourceNotFoundException;
import com.aryan.banking.model.*;
import com.aryan.banking.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;

/**
 * Core business logic: customers, accounts, money movement, cards, budgets, goals.
 * Controllers stay thin; all rules (balance checks, validation) live here.
 */
@Service
public class BankingService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final CardRepository cardRepository;
    private final BudgetRepository budgetRepository;
    private final SavingsGoalRepository goalRepository;
    private final Random random = new Random();

    public BankingService(CustomerRepository customerRepository,
                          AccountRepository accountRepository,
                          TransactionRepository transactionRepository,
                          CardRepository cardRepository,
                          BudgetRepository budgetRepository,
                          SavingsGoalRepository goalRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.cardRepository = cardRepository;
        this.budgetRepository = budgetRepository;
        this.goalRepository = goalRepository;
    }

    // ---------- Customers ----------
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + id));
    }

    public Customer createCustomer(CustomerRequest request) {
        return customerRepository.save(new Customer(
                request.name(), request.email(), request.phone(), request.city()));
    }

    public void deleteCustomer(Long id) {
        customerRepository.delete(getCustomer(id));
    }

    // ---------- Accounts ----------
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id " + id));
    }

    public List<Account> getAccountsByCustomer(Long customerId) {
        getCustomer(customerId);
        return accountRepository.findByCustomerId(customerId);
    }

    @Transactional
    public Account createAccount(AccountRequest request) {
        Customer customer = getCustomer(request.customerId());
        String type = request.accountType() == null ? "SAVINGS" : request.accountType().toUpperCase();
        String number = "5010" + String.format("%08d", random.nextInt(100_000_000));
        Account account = accountRepository.save(
                new Account(number, type, request.openingBalance(), customer));
        if (request.openingBalance() > 0) {
            record(account, "DEPOSIT", request.openingBalance(), "Opening Balance", "Account opened");
        }
        return account;
    }

    // ---------- Money movement ----------
    @Transactional
    public Transaction deposit(Long accountId, MoneyRequest request) {
        Account account = getAccount(accountId);
        account.setBalance(round(account.getBalance() + request.amount()));
        accountRepository.save(account);
        return record(account, "DEPOSIT", request.amount(),
                valueOr(request.category(), "Deposit"),
                valueOr(request.description(), "Cash deposit"));
    }

    @Transactional
    public Transaction withdraw(Long accountId, MoneyRequest request) {
        Account account = getAccount(accountId);
        if (account.getBalance() < request.amount()) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. Available: Rs. " + account.getBalance());
        }
        account.setBalance(round(account.getBalance() - request.amount()));
        accountRepository.save(account);
        return record(account, "WITHDRAW", request.amount(),
                valueOr(request.category(), "Withdrawal"),
                valueOr(request.description(), "Cash withdrawal"));
    }

    /**
     * Transfer is atomic: @Transactional means either both balances update
     * and both transaction rows are saved, or nothing changes at all.
     */
    @Transactional
    public Transaction transfer(TransferRequest request) {
        if (request.fromAccountId().equals(request.toAccountId())) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        Account from = getAccount(request.fromAccountId());
        Account to = getAccount(request.toAccountId());
        if (from.getBalance() < request.amount()) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. Available: Rs. " + from.getBalance());
        }
        from.setBalance(round(from.getBalance() - request.amount()));
        to.setBalance(round(to.getBalance() + request.amount()));
        accountRepository.save(from);
        accountRepository.save(to);
        String note = valueOr(request.description(), "Fund transfer");
        record(to, "TRANSFER_IN", request.amount(), "Transfer",
                note + " (from " + from.getAccountNumber() + ")");
        return record(from, "TRANSFER_OUT", request.amount(), "Transfer",
                note + " (to " + to.getAccountNumber() + ")");
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<Transaction> getTransactionsByAccount(Long accountId) {
        getAccount(accountId);
        return transactionRepository.findByAccountIdOrderByCreatedAtDesc(accountId);
    }

    // ---------- Cards ----------
    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    public Card createCard(CardRequest request) {
        Customer customer = getCustomer(request.customerId());
        String masked = "**** **** **** " + String.format("%04d", random.nextInt(10_000));
        String type = request.cardType() == null ? "DEBIT" : request.cardType().toUpperCase();
        return cardRepository.save(new Card(customer, masked, type,
                request.cardLimit(), 0, valueOr(request.expiryDate(), "12/29")));
    }

    public Card toggleFreeze(Long cardId) {
        Card card = cardRepository.findById(cardId)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found with id " + cardId));
        card.setFrozen(!card.isFrozen());
        return cardRepository.save(card);
    }

    // ---------- Budgets and goals ----------
    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }

    public Budget createBudget(BudgetRequest request) {
        return budgetRepository.save(new Budget(request.category(), request.limitAmount(),
                request.spentAmount(), valueOr(request.month(), "2026-12")));
    }

    public Budget updateBudget(Long id, BudgetRequest request) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Budget not found with id " + id));
        budget.setCategory(request.category());
        budget.setLimitAmount(request.limitAmount());
        budget.setSpentAmount(request.spentAmount());
        if (request.month() != null) {
            budget.setMonth(request.month());
        }
        return budgetRepository.save(budget);
    }

    public List<SavingsGoal> getAllGoals() {
        return goalRepository.findAll();
    }

    public SavingsGoal createGoal(GoalRequest request) {
        return goalRepository.save(new SavingsGoal(request.name(), request.targetAmount(),
                request.savedAmount(), request.deadline()));
    }

    public SavingsGoal addToGoal(Long id, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        SavingsGoal goal = goalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Goal not found with id " + id));
        goal.setSavedAmount(round(goal.getSavedAmount() + amount));
        return goalRepository.save(goal);
    }

    // ---------- helpers ----------
    private Transaction record(Account account, String type, double amount,
                               String category, String description) {
        return transactionRepository.save(new Transaction(
                account, type, amount, category, description, account.getBalance()));
    }

    private String valueOr(String value, String fallback) {
        return (value == null || value.isBlank()) ? fallback : value;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
