package com.parkingsystem.modules.vehicle.dto.request;
import com.parkingsystem.common.util.PlateUtils;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record VehicleRequest(
        @Size(min = 7, max = 15, message = "Plate must be between 7 and 15 characters long!")
        String licensePlate,

        @Size(max = 100,message = "Brand must be maximum 100 characters!")
        String brand,

        @NotBlank(message = "Color can not be blank")
        @Size(max = 50, message = "Color must be maximum 50 characters long!")
        String color,

        @Size(max = 500, message = "Description maximum 500 characters")
        String description,

        @NotNull(message = "Vehicle type can not be null!")
        VehicleType vehicleType
) {
    public VehicleRequest{
        licensePlate = PlateUtils.normalize(licensePlate);
        brand = StringUtils.normalizeSpacesToNull(brand);
        description = StringUtils.trimToNull(description);
        color = StringUtils.normalizeSpaces(color);
    }
}
