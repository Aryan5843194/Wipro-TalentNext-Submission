package com.aryan.banking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LoanRequest(
        @NotNull(message = "Customer id is required") Long customerId,
        String loanType,
        @Positive(message = "Principal must be greater than zero") double principal,
        @Positive(message = "Interest rate must be greater than zero") double interestRate,
        @Positive(message = "Tenure must be greater than zero") int tenureMonths) {
}
