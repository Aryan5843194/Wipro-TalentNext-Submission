package com.aryan.banking.controller;

import com.aryan.banking.model.Transaction;
import com.aryan.banking.service.BankingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final BankingService bankingService;

    public TransactionController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @GetMapping
    public List<Transaction> getAll() {
        return bankingService.getAllTransactions();
    }

    @GetMapping("/account/{accountId}")
    public List<Transaction> getByAccount(@PathVariable Long accountId) {
        return bankingService.getTransactionsByAccount(accountId);
    }
}
