package com.parkingsystem.modules.parkingspot.controller;

import com.parkingsystem.common.pagination.PageResponse;
import com.parkingsystem.common.response.ApiResponse;
import com.parkingsystem.modules.parkingspot.dto.request.ChangeStatusRequest;
import com.parkingsystem.modules.parkingspot.dto.request.SpotFilterRequest;
import com.parkingsystem.modules.parkingspot.dto.request.SpotRequest;
import com.parkingsystem.modules.parkingspot.dto.request.SpotUpdateRequest;
import com.parkingsystem.modules.parkingspot.dto.response.AvailableSpotResponse;
import com.parkingsystem.modules.parkingspot.dto.response.SpotResponse;
import com.parkingsystem.modules.parkingspot.service.SpotService;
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
@RequestMapping("/api/v1/spots")
@RequiredArgsConstructor

public class SpotController {
    private final SpotService spotService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<PageResponse<SpotResponse>>> getAll(
            @ModelAttribute SpotFilterRequest filter,
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable
    ) {
        return ApiResponse.successPage(spotService.getAll(pageable, filter));
    }
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<SpotResponse>> getById(
            @PathVariable @Positive(message = "Spot id must be greater than zero") Long id
    ) {
        return ApiResponse.success(spotService.getById(id));
    }

    @GetMapping("/available")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<PageResponse<AvailableSpotResponse>>> getAllAvailable(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false)
            @Positive(message = "Spot id must be greater than zero")
            Long areaId,
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable
    ) {
        return ApiResponse.successPage(spotService.getAllAvailable(pageable,keyword,areaId));
    }

    @GetMapping("/available/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<AvailableSpotResponse>> getAvailableById(
            @PathVariable @Positive(message = "Spot id must be greater than zero") Long id
    ) {
        return ApiResponse.success(spotService.getAvailableById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SpotResponse>> create(@Valid @RequestBody SpotRequest request) {
        return ApiResponse.created(spotService.create(request));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SpotResponse>> update(
            @PathVariable @Positive(message = "Spot id must be greater than zero") Long id,
            @Valid @RequestBody SpotUpdateRequest spotRequest
            ) {
        return ApiResponse.success(spotService.update(id, spotRequest), "Updated successfully");
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SpotResponse>> updateStatus(
            @PathVariable @Positive(message = "Spot id must be greater than zero") Long id,
            @Valid @RequestBody ChangeStatusRequest  changeStatusRequest
            ){
        return ApiResponse.success(spotService.changeStatus(id, changeStatusRequest), "Parking Spot status updated successfully");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(
            @PathVariable @Positive(message = "Spot id must be greater than zero") Long id
    ) {
        spotService.delete(id);
        return ApiResponse.delete();
    }

}
