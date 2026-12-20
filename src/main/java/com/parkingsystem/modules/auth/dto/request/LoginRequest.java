package com.parkingsystem.modules.auth.dto.request;

import com.parkingsystem.common.validation.StrongPassword;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotBlank(message = "Username cannot be blank")
        @Size(min = 6,max = 30, message = "The username must be between 8 and 72 characters long.")
        String username,

        @NotBlank(message = "Password cannot be blank")
        @StrongPassword
        String password
) {}