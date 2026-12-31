package com.aryan.banking.dto;

import jakarta.validation.constraints.Positive;

public record EmiRequest(
        @Positive(message = "Principal must be greater than zero") double principal,
        @Positive(message = "Interest rate must be greater than zero") double interestRate,
        @Positive(message = "Tenure must be greater than zero") int tenureMonths) {
}
