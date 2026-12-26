package com.parkingsystem.modules.account.dto.request;

import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ChangeStatusRequest(
        @Positive(message = "Account id must be greater than zero")
        @NotNull(message = "Account id cannot be null")
        Long id,

        @NotNull(message = "Account status cannot be null")
        AccountStatus status
) {
}
