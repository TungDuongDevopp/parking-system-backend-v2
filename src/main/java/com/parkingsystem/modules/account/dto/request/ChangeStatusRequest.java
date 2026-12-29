package com.parkingsystem.modules.account.dto.request;

import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import jakarta.validation.constraints.NotNull;

public record ChangeStatusRequest(
        @NotNull(message = "Account status cannot be null")
        AccountStatus status
) {
}
