package com.parkingsystem.modules.auth.dto.request;

import com.parkingsystem.common.validation.StrongPassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest (
        @NotBlank(message = "Username cannot be blank")
        @Size(min = 5, max = 30, message = "The username must be between 5 and 30 characters long")
        String username,

        @NotBlank(message = "Password cannot be blank")
        @StrongPassword
        String password,

        @NotBlank(message = "Email cannot be blank")
        @Email(message = "Invalid email format")
        @Size(max = 255, message = "Email maximum 255 characters")
        String email
){ }
