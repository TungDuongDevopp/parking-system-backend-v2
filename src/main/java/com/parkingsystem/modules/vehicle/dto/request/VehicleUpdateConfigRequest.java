package com.parkingsystem.modules.vehicle.dto.request;

import com.parkingsystem.common.util.PlateUtils;
import com.parkingsystem.common.validation.NullableSize;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;

public record VehicleUpdateConfigRequest(

        @NullableSize(min = 7, max = 15,message = "Plate must be between 7 and 15 characters long!")
        String licensePlate,

        VehicleType vehicleType
) {
    public VehicleUpdateConfigRequest {
        licensePlate = PlateUtils.normalize(licensePlate);
    }
}
