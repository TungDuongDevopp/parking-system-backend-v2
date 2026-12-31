package com.parkingsystem.modules.parkingarea.dto.response;

import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;

public record AreaResponse(
        Long id,
        String parkingCode,
        String name,
        int capacity,
        int currentOccupancy,
        String location,
        String description,
        ParkingAreaStatus status,
        ParkingMode parkingMode,
        VehicleType vehicleType
) {
}
