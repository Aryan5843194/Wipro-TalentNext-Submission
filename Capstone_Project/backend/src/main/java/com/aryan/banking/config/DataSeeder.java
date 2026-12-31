package com.aryan.banking.config;

import com.aryan.banking.model.*;
import com.aryan.banking.repository.*;
import com.aryan.banking.service.LoanService;
import com.aryan.banking.dto.EmiRequest;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

/**
 * Seeds SAMPLE demo data so the app looks alive on first run.
 * This is not real bank data. Because H2 is in-memory, this runs on every start.
 */
@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(CustomerRepository customers,
                               AccountRepository accounts,
                               TransactionRepository transactions,
                               LoanRepository loans,
                               CardRepository cards,
                               BudgetRepository budgets,
                               SavingsGoalRepository goals,
                               LoanService loanService) {
        return args -> {
            if (customers.count() > 0) {
                return;
            }

            Customer aryan = customers.save(new Customer(
                    "Aryan Singh (Sample)", "aryan.sample@example.com", "9000000001", "Bengaluru"));
            Customer priya = customers.save(new Customer(
                    "Priya Sharma (Sample)", "priya.sample@example.com", "9000000002", "Hyderabad"));
            Customer rahul = customers.save(new Customer(
                    "Rahul Verma (Sample)", "rahul.sample@example.com", "9000000003", "Pune"));

            Account savings = accounts.save(new Account("50100123456789", "SAVINGS", 0, aryan));
            Account current = accounts.save(new Account("50100987654321", "CURRENT", 0, aryan));
            Account priyaSavings = accounts.save(new Account("50100555512345", "SAVINGS", 0, priya));
            accounts.save(new Account("50100777798765", "SAVINGS", 25000, rahul));

            // Sample history across the last few months so charts have data.
            addTxn(transactions, savings, "DEPOSIT", 60000, "Salary", "Monthly salary (sample)", 4);
            addTxn(transactions, savings, "WITHDRAW", 7500, "Rent", "PG rent (sample)", 4);
            addTxn(transactions, savings, "WITHDRAW", 4200, "Food", "Groceries and food (sample)", 4);
            addTxn(transactions, savings, "DEPOSIT", 62000, "Salary", "Monthly salary (sample)", 3);
            addTxn(transactions, savings, "WITHDRAW", 7500, "Rent", "PG rent (sample)", 3);
            addTxn(transactions, savings, "WITHDRAW", 3800, "Travel", "Cab and metro (sample)", 3);
            addTxn(transactions, savings, "WITHDRAW", 2500, "Shopping", "Online shopping (sample)", 3);
            addTxn(transactions, savings, "DEPOSIT", 62000, "Salary", "Monthly salary (sample)", 2);
            addTxn(transactions, savings, "WITHDRAW", 7500, "Rent", "PG rent (sample)", 2);
            addTxn(transactions, savings, "WITHDRAW", 5100, "Food", "Groceries and food (sample)", 2);
            addTxn(transactions, savings, "WITHDRAW", 1999, "Bills", "Mobile and internet (sample)", 2);
            addTxn(transactions, savings, "DEPOSIT", 65000, "Salary", "Monthly salary (sample)", 1);
            addTxn(transactions, savings, "WITHDRAW", 7500, "Rent", "PG rent (sample)", 1);
            addTxn(transactions, savings, "WITHDRAW", 4600, "Food", "Groceries and food (sample)", 1);
            addTxn(transactions, savings, "WITHDRAW", 3200, "Travel", "Train ticket (sample)", 1);
            addTxn(transactions, savings, "DEPOSIT", 65000, "Salary", "Monthly salary (sample)", 0);
            addTxn(transactions, savings, "WITHDRAW", 7500, "Rent", "PG rent (sample)", 0);
            addTxn(transactions, savings, "WITHDRAW", 2900, "Shopping", "Online shopping (sample)", 0);

            addTxn(transactions, current, "DEPOSIT", 150000, "Business", "Client payment (sample)", 1);
            addTxn(transactions, current, "WITHDRAW", 40000, "Business", "Vendor payment (sample)", 1);
            addTxn(transactions, priyaSavings, "DEPOSIT", 80000, "Salary", "Monthly salary (sample)", 0);
            addTxn(transactions, priyaSavings, "WITHDRAW", 12000, "Rent", "House rent (sample)", 0);

            accounts.save(savings);
            accounts.save(current);
            accounts.save(priyaSavings);

            double educationEmi = loanService.calculateEmi(new EmiRequest(900000, 9.0, 60)).emi();
            Loan education = new Loan(aryan, "EDUCATION", 900000, 9.0, 60, educationEmi);
            education.setPaidMonths(8);
            loans.save(education);

            double personalEmi = loanService.calculateEmi(new EmiRequest(200000, 12.0, 24)).emi();
            Loan personal = new Loan(priya, "PERSONAL", 200000, 12.0, 24, personalEmi);
            personal.setPaidMonths(5);
            loans.save(personal);

            cards.save(new Card(aryan, "**** **** **** 4821", "DEBIT", 100000, 12500, "12/29"));
            cards.save(new Card(aryan, "**** **** **** 9034", "CREDIT", 200000, 45200, "08/28"));
            cards.save(new Card(priya, "**** **** **** 2210", "DEBIT", 80000, 8300, "03/30"));

            budgets.save(new Budget("Food", 8000, 4600, "2026-12"));
            budgets.save(new Budget("Rent", 10000, 7500, "2026-12"));
            budgets.save(new Budget("Travel", 5000, 3200, "2026-12"));
            budgets.save(new Budget("Shopping", 6000, 2900, "2026-12"));
            budgets.save(new Budget("Bills", 3000, 1999, "2026-12"));

            goals.save(new SavingsGoal("Emergency Fund", 100000, 45000, "2027-06-30"));
            goals.save(new SavingsGoal("New Laptop", 80000, 32000, "2027-03-31"));
            goals.save(new SavingsGoal("Education Loan Prepayment", 200000, 60000, "2027-12-31"));
        };
    }

    private void addTxn(TransactionRepository transactions, Account account, String type,
                        double amount, String category, String description, int monthsAgo) {
        if (type.equals("DEPOSIT") || type.equals("TRANSFER_IN")) {
            account.setBalance(account.getBalance() + amount);
        } else {
            account.setBalance(account.getBalance() - amount);
        }
        Transaction txn = new Transaction(account, type, amount, category, description,
                account.getBalance());
        txn.setCreatedAt(LocalDateTime.now().minusMonths(monthsAgo).minusDays(3));
        transactions.save(txn);
    }
}
