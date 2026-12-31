package com.aryan.banking.dto;

import jakarta.validation.constraints.Positive;

public record MoneyRequest(
        @Positive(message = "Amount must be greater than zero") double amount,
        String category,
        String description) {
}
