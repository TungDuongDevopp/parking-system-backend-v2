package com.parkingsystem.modules.vehicle.controller;

import com.parkingsystem.common.pagination.PageResponse;
import com.parkingsystem.common.response.ApiResponse;
import com.parkingsystem.modules.vehicle.dto.request.VehicleFilterRequest;
import com.parkingsystem.modules.vehicle.dto.request.VehicleRequest;
import com.parkingsystem.modules.vehicle.dto.request.VehicleUpdateAppearanceRequest;
import com.parkingsystem.modules.vehicle.dto.request.VehicleUpdateConfigRequest;
import com.parkingsystem.modules.vehicle.dto.response.MyVehicleResponse;
import com.parkingsystem.modules.vehicle.dto.response.VehicleResponse;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import com.parkingsystem.modules.vehicle.service.VehicleService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/vehicles")
public class VehicleController {
    private final VehicleService vehicleService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<PageResponse<VehicleResponse>>> getAll(
            @ModelAttribute VehicleFilterRequest filter,
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable
            ){
        return ApiResponse.successPage(vehicleService.getAll(pageable,filter));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<VehicleResponse>> getById(
            @PathVariable  @Positive(message = "Vehicle id must be greater than zero!") Long id
    ){
        return ApiResponse.success(vehicleService.getById(id));
    }

    @GetMapping("/me/{id}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<MyVehicleResponse>> getMyVehicleById(
            @PathVariable  @Positive(message = "Vehicle id must be greater than zero!") Long id
    ){
        return ApiResponse.success(vehicleService.getMyVehicleById(id));
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<PageResponse<MyVehicleResponse>>> getAllMyVehicle(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) VehicleType vehicleType,
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable
    ){
        return ApiResponse.successPage(vehicleService.getAllMyVehicles(pageable,keyword,vehicleType));
    }

    @PostMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<MyVehicleResponse>> create(@Valid @RequestBody VehicleRequest vehicleRequest){
        return  ApiResponse.created(vehicleService.create(vehicleRequest));
    }

    @PatchMapping("/me/{id}/appearance")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<MyVehicleResponse>> updateAppearance(
            @Valid @RequestBody VehicleUpdateAppearanceRequest request,
            @PathVariable  @Positive(message = "Vehicle id must be greater than zero!")  Long id){
        return ApiResponse.success(vehicleService.updateAppearance(id,request),"Updated appearance successfully!");
    }
    @PatchMapping("/me/{id}/config")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<MyVehicleResponse>> updateConfig(
            @Valid @RequestBody VehicleUpdateConfigRequest request,
            @PathVariable  @Positive(message = "Vehicle id must be greater than zero")  Long id){
        return ApiResponse.success(vehicleService.updateConfig(id,request),"Updated config successfully!");
    }

    @DeleteMapping("/me/{id}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Void> delete(@PathVariable @Positive(message = "Vehicle id must be greater than zero!") Long id){
        vehicleService.delete(id);
        return  ApiResponse.delete();
    }
}
