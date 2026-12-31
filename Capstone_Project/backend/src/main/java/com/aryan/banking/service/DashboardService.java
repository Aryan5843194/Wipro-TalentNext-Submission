package com.aryan.banking.service;

import com.aryan.banking.dto.DashboardSummary;
import com.aryan.banking.model.Account;
import com.aryan.banking.model.Transaction;
import com.aryan.banking.repository.*;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final LoanRepository loanRepository;
    private final TransactionRepository transactionRepository;

    public DashboardService(AccountRepository accountRepository,
                            CustomerRepository customerRepository,
                            LoanRepository loanRepository,
                            TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.loanRepository = loanRepository;
        this.transactionRepository = transactionRepository;
    }

    public DashboardSummary getSummary() {
        List<Account> accounts = accountRepository.findAll();
        List<Transaction> transactions = transactionRepository.findAll();

        double totalBalance = accounts.stream().mapToDouble(Account::getBalance).sum();
        double income = transactions.stream()
                .filter(t -> t.getType().equals("DEPOSIT") || t.getType().equals("TRANSFER_IN"))
                .mapToDouble(Transaction::getAmount).sum();
        double expenses = transactions.stream()
                .filter(t -> t.getType().equals("WITHDRAW") || t.getType().equals("TRANSFER_OUT"))
                .mapToDouble(Transaction::getAmount).sum();
        double savingsRate = income == 0 ? 0 : Math.max(0, (income - expenses) / income * 100);

        // Spending grouped by category (for the pie chart)
        Map<String, Double> byCategory = transactions.stream()
                .filter(t -> t.getType().equals("WITHDRAW") || t.getType().equals("TRANSFER_OUT"))
                .collect(Collectors.groupingBy(
                        t -> t.getCategory() == null ? "Other" : t.getCategory(),
                        Collectors.summingDouble(Transaction::getAmount)));
        List<Map<String, Object>> spending = new ArrayList<>();
        byCategory.forEach((category, amount) -> spending.add(Map.of(
                "category", category, "amount", round(amount))));

        // Income vs expenses grouped by month (for the bar chart)
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MMM yyyy");
        Map<String, double[]> byMonth = new TreeMap<>();
        for (Transaction t : transactions) {
            String month = t.getCreatedAt().format(fmt);
            double[] pair = byMonth.computeIfAbsent(month, k -> new double[2]);
            if (t.getType().equals("DEPOSIT") || t.getType().equals("TRANSFER_IN")) {
                pair[0] += t.getAmount();
            } else {
                pair[1] += t.getAmount();
            }
        }
        List<Map<String, Object>> cashflow = new ArrayList<>();
        byMonth.forEach((month, pair) -> cashflow.add(Map.of(
                "month", month, "income", round(pair[0]), "expenses", round(pair[1]))));

        long activeLoans = loanRepository.findAll().stream()
                .filter(l -> "ACTIVE".equals(l.getStatus())).count();

        return new DashboardSummary(
                round(totalBalance), round(income), round(expenses), round(savingsRate),
                accounts.size(), customerRepository.count(), activeLoans,
                spending, cashflow);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
