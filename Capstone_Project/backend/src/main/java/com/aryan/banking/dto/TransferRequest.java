package com.aryan.banking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TransferRequest(
        @NotNull(message = "From account is required") Long fromAccountId,
        @NotNull(message = "To account is required") Long toAccountId,
        @Positive(message = "Amount must be greater than zero") double amount,
        String description) {
}
