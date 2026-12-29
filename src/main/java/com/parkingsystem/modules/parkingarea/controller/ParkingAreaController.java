package com.parkingsystem.modules.parkingarea.controller;

import com.parkingsystem.common.pagination.PageResponse;
import com.parkingsystem.common.response.ApiResponse;
import com.parkingsystem.modules.parkingarea.dto.request.AreaFilterRequest;
import com.parkingsystem.modules.parkingarea.dto.request.AreaRequest;
import com.parkingsystem.modules.parkingarea.dto.request.AreaUpdateConfigRequest;
import com.parkingsystem.modules.parkingarea.dto.request.AreaUpdateInfoRequest;
import com.parkingsystem.modules.parkingarea.dto.request.AvailableAreaFilterRequest;
import com.parkingsystem.modules.parkingarea.dto.request.ChangeStatusRequest;
import com.parkingsystem.modules.parkingarea.dto.response.AreaResponse;
import com.parkingsystem.modules.parkingarea.dto.response.AvailableAreaResponse;
import com.parkingsystem.modules.parkingarea.service.AreaService;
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
@RequestMapping("/api/v1/areas")
@RequiredArgsConstructor
public class ParkingAreaController {

    private final AreaService areaService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<AreaResponse>>> getAll(
            @ModelAttribute AreaFilterRequest filter,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ApiResponse.successPage(areaService.getAll(pageable, filter));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<AreaResponse>> getById(
            @PathVariable @Positive(message = "Area id must be greater than zero") Long id
    ) {
        return ApiResponse.success(areaService.getById(id));
    }

    @GetMapping("/available")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<PageResponse<AvailableAreaResponse>>> getAllAvailable(
            @ModelAttribute AvailableAreaFilterRequest filter,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ApiResponse.successPage(areaService.getAllAvailable(pageable, filter));
    }

    @GetMapping("/available/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<AvailableAreaResponse>> getAvailableById(
            @PathVariable @Positive(message = "Area id must be greater than zero") Long id
    ) {
        return ApiResponse.success(areaService.getAvailableById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<AreaResponse>> create(@Valid @RequestBody AreaRequest request) {
        return ApiResponse.created(areaService.create(request));
    }

    @PatchMapping("/{id}/info")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<AreaResponse>> updateInfo(
            @PathVariable @Positive(message = "Area id must be greater than zero") Long id,
            @Valid @RequestBody AreaUpdateInfoRequest request
    ) {
        return ApiResponse.success(areaService.updateInfo(id, request), "Updated info successfully");
    }

    @PatchMapping("/{id}/config")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<AreaResponse>> updateConfig(
            @PathVariable @Positive(message = "Area id must be greater than zero") Long id,
            @Valid @RequestBody AreaUpdateConfigRequest request
    ) {
        return ApiResponse.success(areaService.updateConfig(id, request), "Updated config successfully");
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<AreaResponse>> changeStatus(
            @PathVariable @Positive(message = "Area id must be greater than zero") Long id,
            @Valid @RequestBody ChangeStatusRequest request
    ) {
        return ApiResponse.success(areaService.changeStatus(id, request), "Parking area status updated successfully");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(
            @PathVariable @Positive(message = "Area id must be greater than zero") Long id
    ) {
        areaService.delete(id);
        return ApiResponse.delete();
    }
}
