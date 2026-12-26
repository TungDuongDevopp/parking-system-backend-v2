package com.parkingsystem.modules.staff.controller;

import com.parkingsystem.common.pagination.PageResponse;
import com.parkingsystem.common.response.ApiResponse;
import com.parkingsystem.modules.staff.dto.request.ChangeProfileRequest;
import com.parkingsystem.modules.staff.dto.request.ChangeStatusRequest;
import com.parkingsystem.modules.staff.dto.request.StaffFilterRequest;
import com.parkingsystem.modules.staff.dto.request.StaffRequest;
import com.parkingsystem.modules.staff.dto.request.StaffUpdateRequest;
import com.parkingsystem.modules.staff.dto.response.StaffResponse;
import com.parkingsystem.modules.staff.service.StaffService;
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
@RequestMapping("/api/v1/staffs")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<StaffResponse>>> getAll(
            @ModelAttribute StaffFilterRequest filter,
            @PageableDefault(sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ApiResponse.successPage(staffService.getAll(pageable, filter));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StaffResponse>> getById(
            @PathVariable @Positive(message = "Staff id must be greater than zero") Long id
    ) {
        return ApiResponse.success(staffService.getById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StaffResponse>> create(
            @RequestParam @Positive(message = "Account id must be greater than zero") Long accountId,
            @Valid @RequestBody StaffRequest request
    ) {
        return ApiResponse.created(staffService.create(request, accountId));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StaffResponse>> update(
            @PathVariable @Positive(message = "Staff id must be greater than zero") Long id,
            @Valid @RequestBody StaffUpdateRequest request
    ) {
        return ApiResponse.success(staffService.update(request, id), "Updated successfully");
    }

    @PatchMapping("/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StaffResponse>> changeStatus(
            @Valid @RequestBody ChangeStatusRequest request
    ) {
        return ApiResponse.success(staffService.changeStatus(request), "Staff status updated successfully");
    }

    @PatchMapping("/me")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<ApiResponse<StaffResponse>> changeProfile(
            @Valid @RequestBody ChangeProfileRequest request
    ) {
        return ApiResponse.success(staffService.changeProfile(request), "Change profile successfully");
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<ApiResponse<StaffResponse>> getMyProfile() {
        return ApiResponse.success(staffService.getMyProfile());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(
            @PathVariable @Positive(message = "Staff id must be greater than zero") Long id
    ) {
        staffService.delete(id);
        return ApiResponse.delete();
    }
}
