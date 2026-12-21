package com.parkingsystem.modules.auth.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotBlank(message = "Username cannot be blank")
        @Size(min = 5,max = 30, message = "The username must be between 5 and 30 characters long.")
        String username,

        @NotBlank(message = "Password cannot be blank")
        String password
) {}