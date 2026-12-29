package com.parkingsystem.modules.parkingarea.mapper;

import com.parkingsystem.modules.parkingarea.dto.request.AreaRequest;
import com.parkingsystem.modules.parkingarea.dto.response.AreaResponse;
import com.parkingsystem.modules.parkingarea.dto.response.AvailableAreaResponse;
import com.parkingsystem.modules.parkingarea.entity.ParkingArea;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface AreaMapper {
    ParkingArea toEntity(AreaRequest request);
    AreaResponse toResponse(ParkingArea parkingArea);
    AvailableAreaResponse toAvailableResponse(ParkingArea parkingArea);
}
