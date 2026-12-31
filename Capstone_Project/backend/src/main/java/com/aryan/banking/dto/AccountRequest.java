package com.aryan.banking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record AccountRequest(
        @NotNull(message = "Customer id is required") Long customerId,
        String accountType,
        @PositiveOrZero(message = "Opening balance cannot be negative") double openingBalance) {
}
