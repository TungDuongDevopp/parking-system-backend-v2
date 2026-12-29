package com.parkingsystem.modules.staff.dto.request;

import com.parkingsystem.modules.staff.entity.enumerate.StaffStatus;
import jakarta.validation.constraints.NotNull;

public record ChangeStatusRequest(
        @NotNull(message = "Staff status can not be null")
        StaffStatus status
) {
}
