package com.aryan.banking.controller;

import com.aryan.banking.dto.AccountRequest;
import com.aryan.banking.dto.MoneyRequest;
import com.aryan.banking.dto.TransferRequest;
import com.aryan.banking.model.Account;
import com.aryan.banking.model.Transaction;
import com.aryan.banking.service.BankingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final BankingService bankingService;

    public AccountController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @GetMapping
    public List<Account> getAll() {
        return bankingService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public Account getById(@PathVariable Long id) {
        return bankingService.getAccount(id);
    }

    @GetMapping("/customer/{customerId}")
    public List<Account> getByCustomer(@PathVariable Long customerId) {
        return bankingService.getAccountsByCustomer(customerId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Account create(@Valid @RequestBody AccountRequest request) {
        return bankingService.createAccount(request);
    }

    @PostMapping("/{id}/deposit")
    public Transaction deposit(@PathVariable Long id, @Valid @RequestBody MoneyRequest request) {
        return bankingService.deposit(id, request);
    }

    @PostMapping("/{id}/withdraw")
    public Transaction withdraw(@PathVariable Long id, @Valid @RequestBody MoneyRequest request) {
        return bankingService.withdraw(id, request);
    }

    @PostMapping("/transfer")
    public Transaction transfer(@Valid @RequestBody TransferRequest request) {
        return bankingService.transfer(request);
    }
}
