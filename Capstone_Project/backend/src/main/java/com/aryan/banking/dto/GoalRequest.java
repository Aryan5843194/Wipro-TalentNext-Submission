package com.aryan.banking.dto;

import jakarta.validation.constraints.NotBlank;

public record GoalRequest(
        @NotBlank(message = "Goal name is required") String name,
        double targetAmount,
        double savedAmount,
        String deadline) {
}
