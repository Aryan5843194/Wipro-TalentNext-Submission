package com.aryan.capstone.student.dto;
import com.aryan.capstone.student.model.Role;
import jakarta.validation.constraints.*;
public class AuthDtos {
    public record RegisterRequest(@NotBlank String name, @Email @NotBlank String email,
                                  @Size(min = 6) String password, String course, Role role) {}
    public record LoginRequest(@Email @NotBlank String email, @NotBlank String password) {}
    public record AuthResponse(String token, String email, Role role) {}
}
