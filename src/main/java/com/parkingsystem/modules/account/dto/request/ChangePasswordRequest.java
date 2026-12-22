package com.parkingsystem.modules.account.dto.request;

import com.parkingsystem.common.validation.StrongPassword;
import jakarta.validation.constraints.NotBlank;

public record ChangePasswordRequest(
        @NotBlank(message = "Password cannot be blank")
        String oldPassword,
        @NotBlank(message = "Password cannot be blank")
        @StrongPassword
        String newPassword) {
}
