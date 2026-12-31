package com.parkingsystem.modules.parkingarea.dto.request;


import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaType;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import jakarta.validation.constraints.*;

public record AreaRequest(
        @NotBlank(message = "Parking code can not be blank")
        @Size(max = 30, message = "Parking code maximum 30 characters")
        String parkingCode,

        @NotBlank(message = "Name can not be blank")
        @Size(max = 30, message = "Name maximum 30 characters")
        String name,

        @Positive(message = "Capacity must be greater than zero")
        @NotNull(message = "Capacity can not be null")
        Integer capacity,

        @NotBlank(message = "Location can not be blank")
        @Size(max = 255 ,message = "Location maximum 255 characters")
        String location,

        @Size(max = 500, message = "Description maximum 500 characters")
        String description,

        @NotNull(message = "Parking mode can not be null")
        ParkingMode parkingMode,

        @NotNull(message = "Vehicle Type can not be null")
        VehicleType vehicleType,

        @NotNull(message = "Area Type can not be null")
        ParkingAreaType areaType

) {
    public AreaRequest{
        parkingCode = StringUtils.normalizeSpaces(parkingCode);
        name = StringUtils.normalizeSpaces(name);
        location = StringUtils.normalizeSpaces(location);
        description = StringUtils.trimToNull(description);
    }
}
