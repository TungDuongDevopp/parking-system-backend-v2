package com.parkingsystem.modules.account.controller;

import com.parkingsystem.common.pagination.PageResponse;
import com.parkingsystem.common.response.ApiResponse;
import com.parkingsystem.modules.account.dto.request.AccountFilterRequest;
import com.parkingsystem.modules.account.dto.request.AccountRequest;
import com.parkingsystem.modules.account.dto.request.ChangePasswordRequest;
import com.parkingsystem.modules.account.dto.request.ChangeStatusRequest;
import com.parkingsystem.modules.account.dto.response.AccountResponse;
import com.parkingsystem.modules.account.service.AccountService;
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
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<AccountResponse>>> findAll(
            @ModelAttribute AccountFilterRequest filter,
            @PageableDefault(sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ApiResponse.successPage(accountService.getAll(pageable, filter));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<AccountResponse>> findById(
            @PathVariable @Positive(message = "Account id must be greater than zero") Long id
    ) {
        return ApiResponse.success(accountService.getById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<AccountResponse>> create(@Valid @RequestBody AccountRequest request) {
        return ApiResponse.created(accountService.create(request));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> changeStatus(
            @PathVariable @Positive(message = "Account id must be greater than zero") Long id,
            @Valid @RequestBody ChangeStatusRequest request
    ) {
        accountService.changeStatus(id, request);
        return ApiResponse.success(null, "Account status updated successfully");
    }

    @DeleteMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Void> deleteMe() {
        accountService.deleteMe();
        return ApiResponse.delete();
    }

    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<AccountResponse>> getMyAccount(){
        return ApiResponse.success(accountService.getMyAccount());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteById(
            @PathVariable @Positive(message = "Account id must be greater than zero") Long id
    ) {
        accountService.deleteById(id);
        return ApiResponse.delete();
    }

    @PatchMapping("/me/password")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Void>> changePassword(@Valid @RequestBody ChangePasswordRequest request) {
        accountService.changePassword(request);
        return ApiResponse.success(null, "Password changed successfully");
    }
}
