package com.example.board.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistrationForm(
        @NotBlank(message = "Username is required")
        @Size(max = 255, message = "Username must be 255 characters or less")
        String username,

        @NotBlank(message = "Password is required")
        String password
) {
}
