package com.parkingsystem.modules.parkingspot.dto.request;

import com.parkingsystem.modules.parkingspot.entity.enumerate.ParkingSpotStatus;
import jakarta.validation.constraints.NotNull;

public record ChangeStatusRequest(
        @NotNull(message = "Spot Status can not be null")
        ParkingSpotStatus status
) {
}
