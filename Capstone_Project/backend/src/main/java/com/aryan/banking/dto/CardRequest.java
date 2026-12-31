package com.aryan.banking.dto;

import jakarta.validation.constraints.NotNull;

public record CardRequest(
        @NotNull(message = "Customer id is required") Long customerId,
        String cardType,
        double cardLimit,
        String expiryDate) {
}
