package com.parkingsystem.modules.parkingarea.dto.request;

import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaType;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import jakarta.validation.constraints.Positive;

public record AreaUpdateConfigRequest(
        @Positive(message = "Capacity must be greater than zero")
        Integer capacity,

        ParkingMode parkingMode,

        VehicleType vehicleType,

        ParkingAreaType areaType
) {
}
