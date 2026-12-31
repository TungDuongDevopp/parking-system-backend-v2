package com.parkingsystem.modules.vehicle.dto.response;

import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;

public record VehicleResponse(
        Long id,
        Long customerId,
        String customerName,
        String licensePlate,
        String brand,
        String color,
        String description,
        VehicleType vehicleType
) {
}
