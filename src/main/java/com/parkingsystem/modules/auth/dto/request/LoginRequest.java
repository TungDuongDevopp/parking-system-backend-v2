package com.parkingsystem.modules.auth.dto.request;

import com.parkingsystem.common.util.StringUtils;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(

        @NotBlank(message = "Identifier cannot be blank")
        @Size(min = 5, max = 255, message = "The identifier must be between 5 and 255 characters long.")
        String identifier,

        @NotBlank(message = "Password cannot be blank")
        String password

) {
    public LoginRequest {
        identifier = StringUtils.trim(identifier);
    }
}