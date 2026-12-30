package com.parkingsystem.modules.parkingspot.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.parkingspot.entity.enumerate.ParkingSpotStatus;

public record SpotFilterRequest(
        String keyword,
        ParkingSpotStatus status,
        Long areaId
) {
    public SpotFilterRequest {
        keyword = StringUtils.normalizeSpacesToNull(keyword);
    }
}
