package com.aryan.banking.service;

import com.aryan.banking.dto.EmiRequest;
import com.aryan.banking.dto.EmiResponse;
import com.aryan.banking.dto.LoanRequest;
import com.aryan.banking.exception.ResourceNotFoundException;
import com.aryan.banking.model.Customer;
import com.aryan.banking.model.Loan;
import com.aryan.banking.repository.CustomerRepository;
import com.aryan.banking.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final CustomerRepository customerRepository;

    public LoanService(LoanRepository loanRepository, CustomerRepository customerRepository) {
        this.loanRepository = loanRepository;
        this.customerRepository = customerRepository;
    }

    /**
     * EMI formula:  EMI = P * r * (1+r)^n / ((1+r)^n - 1)
     * P = principal, r = monthly interest rate (annual rate / 12 / 100),
     * n = tenure in months.
     */
    public EmiResponse calculateEmi(EmiRequest request) {
        double r = request.interestRate() / 12.0 / 100.0;
        int n = request.tenureMonths();
        double factor = Math.pow(1 + r, n);
        double emi = request.principal() * r * factor / (factor - 1);
        double totalPayable = emi * n;
        return new EmiResponse(
                round(request.principal()),
                request.interestRate(),
                n,
                round(emi),
                round(totalPayable),
                round(totalPayable - request.principal()));
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public Loan applyLoan(LoanRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id " + request.customerId()));
        EmiResponse emi = calculateEmi(new EmiRequest(
                request.principal(), request.interestRate(), request.tenureMonths()));
        String type = request.loanType() == null ? "PERSONAL" : request.loanType().toUpperCase();
        return loanRepository.save(new Loan(customer, type, request.principal(),
                request.interestRate(), request.tenureMonths(), emi.emi()));
    }

    public Loan payEmi(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found with id " + loanId));
        if ("CLOSED".equals(loan.getStatus())) {
            throw new IllegalArgumentException("Loan is already closed");
        }
        loan.setPaidMonths(loan.getPaidMonths() + 1);
        if (loan.getPaidMonths() >= loan.getTenureMonths()) {
            loan.setStatus("CLOSED");
        }
        return loanRepository.save(loan);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
