package com.parkingsystem.modules.parkingspot.mapper;

import com.parkingsystem.modules.parkingspot.dto.request.SpotRequest;
import com.parkingsystem.modules.parkingspot.dto.response.AvailableSpotResponse;
import com.parkingsystem.modules.parkingspot.dto.response.SpotResponse;
import com.parkingsystem.modules.parkingspot.entity.ParkingSpot;
import org.mapstruct.Mapper;

import org.mapstruct.Mapping;
import org.mapstruct.Mappings;


@Mapper(componentModel = "spring")
public interface SpotMapper {
    ParkingSpot toEntity(SpotRequest spotRequest);

    @Mappings({
            @Mapping(source = "parkingArea.id",target = "areaId"),
            @Mapping(source = "parkingArea.parkingCode",target = "areaCode"),
            @Mapping(source = "parkingArea.name",target = "areaName")
    })
    SpotResponse toResponse(ParkingSpot spot);

    @Mappings({
            @Mapping(source = "parkingArea.id",target = "areaId"),
            @Mapping(source = "parkingArea.name",target = "areaName")
    })
    AvailableSpotResponse toAvailableResponse(ParkingSpot spot);
}
