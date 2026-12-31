package com.parkingsystem.modules.vehicle.dto.response;

import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;

public  record MyVehicleResponse(
        Long id,
        String licensePlate,
        String brand,
        String color,
        String description,
        VehicleType vehicleType
) {
}
