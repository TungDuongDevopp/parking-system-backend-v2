package com.parkingsystem.modules.vehicle.service;

import com.parkingsystem.modules.vehicle.dto.request.VehicleFilterRequest;
import com.parkingsystem.modules.vehicle.dto.request.VehicleRequest;
import com.parkingsystem.modules.vehicle.dto.request.VehicleUpdateAppearanceRequest;
import com.parkingsystem.modules.vehicle.dto.request.VehicleUpdateConfigRequest;
import com.parkingsystem.modules.vehicle.dto.response.MyVehicleResponse;
import com.parkingsystem.modules.vehicle.dto.response.VehicleResponse;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VehicleService {
    Page<VehicleResponse> getAll (Pageable pageable, VehicleFilterRequest request);
    VehicleResponse getById (Long id);
    Page<MyVehicleResponse> getAllMyVehicles (Pageable pageable, String keyword, VehicleType vehicleType);
    MyVehicleResponse getMyVehicleById(Long id);
    MyVehicleResponse create (VehicleRequest request);
    MyVehicleResponse updateAppearance (Long id, VehicleUpdateAppearanceRequest request);
    MyVehicleResponse updateConfig (Long id, VehicleUpdateConfigRequest request);
    void delete (Long id);
}
