package com.parkingsystem.modules.role.controller;

import com.parkingsystem.common.pagination.PageResponse;
import com.parkingsystem.common.response.ApiResponse;
import com.parkingsystem.modules.role.dto.request.RoleRequest;
import com.parkingsystem.modules.role.dto.request.RoleUpdateRequest;
import com.parkingsystem.modules.role.dto.response.RoleResponse;
import com.parkingsystem.modules.role.service.RoleService;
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
@RequestMapping("/api/v1/roles")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class RoleController {
    private final RoleService roleService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<RoleResponse>>> getAll(
            @RequestParam(required = false) String keyword,
            @PageableDefault(sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ApiResponse.successPage(roleService.getAll(keyword, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RoleResponse>> getById(
            @PathVariable @Positive(message = "Role id must be greater than zero") Long id
    ) {
        return ApiResponse.success(roleService.getById(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RoleResponse>> create(@Valid @RequestBody RoleRequest request) {
        return ApiResponse.created(roleService.create(request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<RoleResponse>> update(
            @PathVariable @Positive(message = "Role id must be greater than zero") Long id,
            @Valid @RequestBody RoleUpdateRequest request
    ) {
        return ApiResponse.success(roleService.update(id, request), "Updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable @Positive(message = "Role id must be greater than zero") Long id
    ) {
        roleService.delete(id);
        return ApiResponse.delete();
    }
}
