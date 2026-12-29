package com.parkingsystem.modules.parkingarea.dto.request;


import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.vehicle.enumerate.VehicleType;
import jakarta.validation.constraints.*;

public record AreaRequest(
        @NotBlank(message = "Parking code can not be blank")
        @Size(max = 30, message = "Parking code maximum 30 characters")
        String parkingCode,

        @NotBlank(message = "Name can not be blank")
        @Size(max = 30, message = "Name maximum 30 characters")
        String name,

        @Positive(message = "Capacity must be greater than zero")
        int capacity,

        @NotBlank(message = "Location can not be blank")
        @Size(max = 255 ,message = "Location maximum 255 characters")
        String location,

        @Size(max = 500, message = "Description maximum 500 characters")
        String description,

        @NotNull(message = "Parking mode can not be null")
        ParkingMode parkingMode,

        @NotNull(message = "Vehicle Type can not be null")
        VehicleType vehicleType

) {
    public AreaRequest{
        parkingCode = StringUtils.trim(parkingCode);
        name = StringUtils.trim(name);
        location = StringUtils.trim(location);
        description = StringUtils.trimToNull(description);
    }
}
