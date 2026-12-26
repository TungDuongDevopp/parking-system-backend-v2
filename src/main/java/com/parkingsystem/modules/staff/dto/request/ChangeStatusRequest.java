package com.parkingsystem.modules.staff.dto.request;

import com.parkingsystem.modules.staff.entity.enumerate.StaffStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ChangeStatusRequest(
        @NotNull(message = "Id can not be null")
        @Positive(message = "Id must greater than zero")
        Long id,

        @NotNull(message = "Staff status can not be null")
        StaffStatus status
) {
}
