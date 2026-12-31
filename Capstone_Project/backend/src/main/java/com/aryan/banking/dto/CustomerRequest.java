package com.aryan.banking.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CustomerRequest(
        @NotBlank(message = "Name is required") String name,
        @Email(message = "Email must be valid") String email,
        String phone,
        String city) {
}
