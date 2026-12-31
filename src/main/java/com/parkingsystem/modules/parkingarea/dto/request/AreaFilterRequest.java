package com.parkingsystem.modules.parkingarea.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaType;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;

public record AreaFilterRequest(
        String keyword,
        Integer minCapacity,
        Integer maxCapacity,
        Integer minCurrentOccupancy,
        Integer maxCurrentOccupancy,
        ParkingAreaStatus status,
        ParkingMode parkingMode,
        VehicleType vehicleType,
        ParkingAreaType areaType
) {
    public AreaFilterRequest{
        keyword = StringUtils.normalizeSpacesToNull(keyword);
    }
}
