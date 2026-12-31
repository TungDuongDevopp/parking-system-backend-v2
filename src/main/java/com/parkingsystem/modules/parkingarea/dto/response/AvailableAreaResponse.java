package com.parkingsystem.modules.parkingarea.dto.response;

import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaType;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;

public record AvailableAreaResponse(
        Long id,
        String name,
        int capacity,
        int currentOccupancy,
        String location,
        String description,
        ParkingMode parkingMode,
        VehicleType vehicleType,
        ParkingAreaType areaType
) {
}
