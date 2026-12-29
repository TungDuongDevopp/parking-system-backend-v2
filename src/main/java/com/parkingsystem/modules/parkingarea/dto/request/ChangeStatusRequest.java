package com.parkingsystem.modules.parkingarea.dto.request;

import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ChangeStatusRequest(
        @NotNull(message = "Area id can not be null")
        @Positive(message = "Area id must greater than zero")
        Long id,

        @NotNull(message = "Area status can not be null")
        ParkingAreaStatus status) {
}
