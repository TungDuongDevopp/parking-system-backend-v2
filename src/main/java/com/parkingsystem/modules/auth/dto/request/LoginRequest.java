package com.parkingsystem.modules.auth.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(

        @Size(min = 5,max = 255, message = "The identifier must be between 5 and 30 characters long.")
        String identifier,

        @NotBlank(message = "Password cannot be blank")
        String password

) {}