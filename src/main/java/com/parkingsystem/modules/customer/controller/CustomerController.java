package com.parkingsystem.modules.customer.controller;

import com.parkingsystem.common.pagination.PageResponse;
import com.parkingsystem.common.response.ApiResponse;
import com.parkingsystem.modules.customer.dto.request.CustomerUpdateRequest;
import com.parkingsystem.modules.customer.dto.response.CustomerResponse;
import com.parkingsystem.modules.customer.service.CustomerService;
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
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    private final CustomerService customerService;

    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CustomerResponse>>> getAll(
            @RequestParam(required = false) String keyword,
            @PageableDefault(sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ){
        return ApiResponse.successPage(customerService.getAll(keyword,pageable));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getById(
            @PathVariable @Positive(message = "Customer id must be greater than zero") Long id
    ) {
        return ApiResponse.success(customerService.getById(id));
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<CustomerResponse>> getMyProfile() {
        return ApiResponse.success(customerService.getMyProfile());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> update(
            @PathVariable @Positive(message = "Customer id must be greater than zero") Long id,
            @Valid @RequestBody CustomerUpdateRequest request
    ) {
        return ApiResponse.success(customerService.update(id, request), "Updated successfully");
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @PatchMapping("/me")
    public ResponseEntity<ApiResponse<CustomerResponse>> changeProfile(
            @Valid @RequestBody CustomerUpdateRequest request
    ) {
        return ApiResponse.success(customerService.changeProfile(request), "Change profile successfully");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable @Positive(message = "Customer id must be greater than zero") Long id
    ) {
        customerService.delete(id);
        return ApiResponse.delete();
    }
}
