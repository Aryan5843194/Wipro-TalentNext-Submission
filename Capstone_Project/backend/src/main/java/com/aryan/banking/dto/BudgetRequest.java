package com.aryan.banking.dto;

import jakarta.validation.constraints.NotBlank;

public record BudgetRequest(
        @NotBlank(message = "Category is required") String category,
        double limitAmount,
        double spentAmount,
        String month) {
}
