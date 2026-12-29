package com.parkingsystem.modules.parkingarea.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.common.validation.NullOrNotBlank;
import com.parkingsystem.common.validation.NullableSize;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.vehicle.enumerate.VehicleType;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record AreaUpdateRequest(
        @NullOrNotBlank(message = "Parking code can not be blank")
        @Size(max = 30, message = "Parking code maximum 30 characters")
        String parkingCode,

        @NullOrNotBlank(message = "Name can not be blank")
        @Size(max = 30, message = "Name maximum 30 characters")
        String name,

        @Positive(message = "Capacity must be greater than zero")
        Integer capacity,

        @NullOrNotBlank(message = "Location can not be blank")
        @Size(max = 255, message = "Location maximum 255 characters")
        String location,

        @NullableSize(max = 500, message = "Description maximum 500 characters")
        String description,

        ParkingMode parkingMode,

        VehicleType vehicleType
) {
    public AreaUpdateRequest{
        parkingCode = StringUtils.trim(parkingCode);
        name = StringUtils.trim(name);
        location = StringUtils.trim(location);
        description = StringUtils.trim(description);
    }
}
