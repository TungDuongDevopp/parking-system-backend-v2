package com.parkingsystem.modules.account.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.common.validation.StrongPassword;
import jakarta.validation.constraints.*;

public record AccountRequest(
        @NotBlank(message = "Username cannot be blank")
        @Size(min = 6, max = 30, message = "The username must be between 6 and 30 characters long")
        @Pattern(regexp = "^[^@\\s]+$", message = "Username cannot contain '@' or whitespace")
        String username,

        @NotBlank(message = "Password cannot be blank")
        @StrongPassword
        String password,

        @NotBlank(message = "Email cannot be blank")
        @Email(message = "Invalid email format")
        @Size(max = 255, message = "Email maximum 255 characters")
        String email,
        @Positive(message = "Role id must greater than zero")
        @NotNull(message = "Role id can not be null")
        Long roleId
) {
    public AccountRequest {
        username = StringUtils.trim(username);
        email = StringUtils.trim(email);
    }
}
