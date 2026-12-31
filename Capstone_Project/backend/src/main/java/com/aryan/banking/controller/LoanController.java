package com.aryan.banking.controller;

import com.aryan.banking.dto.EmiRequest;
import com.aryan.banking.dto.EmiResponse;
import com.aryan.banking.dto.LoanRequest;
import com.aryan.banking.model.Loan;
import com.aryan.banking.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    public List<Loan> getAll() {
        return loanService.getAllLoans();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Loan apply(@Valid @RequestBody LoanRequest request) {
        return loanService.applyLoan(request);
    }

    @PostMapping("/calculate-emi")
    public EmiResponse calculateEmi(@Valid @RequestBody EmiRequest request) {
        return loanService.calculateEmi(request);
    }

    @PostMapping("/{id}/pay-emi")
    public Loan payEmi(@PathVariable Long id) {
        return loanService.payEmi(id);
    }
}
