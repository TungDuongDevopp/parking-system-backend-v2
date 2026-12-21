package com.parkingsystem.modules.role.service;

import com.parkingsystem.modules.role.dto.request.RoleRequest;
import com.parkingsystem.modules.role.dto.request.RoleUpdateRequest;
import com.parkingsystem.modules.role.dto.response.RoleResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RoleService {
    RoleResponse getById(Long id);
    RoleResponse create(RoleRequest request);
    RoleResponse update(Long id, RoleUpdateRequest request);
    void delete(Long id);
    Page<RoleResponse> getAll(String keyword, Pageable pageable);
}
