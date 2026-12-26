package com.parkingsystem.modules.staff.service;

import com.parkingsystem.modules.staff.dto.request.*;
import com.parkingsystem.modules.staff.dto.response.StaffResponse;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StaffService {
    StaffResponse getById(Long id);
    Page<StaffResponse> getAll(Pageable pageable, StaffFilterRequest request);
    StaffResponse create(StaffRequest staffRequest,Long accountId);
    StaffResponse update(StaffUpdateRequest request, Long id);
    void delete(Long id);
    StaffResponse changeStatus(ChangeStatusRequest changeStatusRequest);
    StaffResponse changeProfile(ChangeProfileRequest changeProfileRequest);
    StaffResponse getMyProfile();
}
