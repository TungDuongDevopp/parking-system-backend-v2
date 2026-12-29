package com.parkingsystem.modules.parkingarea.dto.request;

import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import jakarta.validation.constraints.NotNull;

public record ChangeStatusRequest(
        @NotNull(message = "Area status can not be null")
        ParkingAreaStatus status) {
}
