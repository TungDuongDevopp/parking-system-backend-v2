package com.parkingsystem.modules.vehicle.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;

public record VehicleFilterRequest(
        String keyword,
        Long customerId,
        VehicleType vehicleType
) {
    public VehicleFilterRequest {
        keyword = StringUtils.normalizeSpacesToNull(keyword);
    }
}
