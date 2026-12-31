package com.parkingsystem.modules.vehicle.mapper;

import com.parkingsystem.modules.vehicle.dto.request.VehicleRequest;
import com.parkingsystem.modules.vehicle.dto.response.MyVehicleResponse;
import com.parkingsystem.modules.vehicle.dto.response.VehicleResponse;
import com.parkingsystem.modules.vehicle.entity.Vehicle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface VehicleMapper {
    Vehicle toEntity(VehicleRequest request);

    @Mappings({
            @Mapping(source = "customer.id", target = "customerId"),
            @Mapping(source = "customer.name", target = "customerName")
    })
    VehicleResponse toResponse(Vehicle vehicle);

    MyVehicleResponse toMyVehicle(Vehicle vehicle);
}
