package com.parkingsystem.modules.parkingspot.service;

import com.parkingsystem.modules.parkingspot.dto.request.ChangeStatusRequest;
import com.parkingsystem.modules.parkingspot.dto.request.SpotFilterRequest;
import com.parkingsystem.modules.parkingspot.dto.request.SpotRequest;
import com.parkingsystem.modules.parkingspot.dto.request.SpotUpdateRequest;
import com.parkingsystem.modules.parkingspot.dto.response.AvailableSpotResponse;
import com.parkingsystem.modules.parkingspot.dto.response.SpotResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SpotService {
    Page<SpotResponse> getAll(Pageable pageable, SpotFilterRequest request);
    SpotResponse getById(Long id);
    Page<AvailableSpotResponse> getAllAvailable(Pageable pageable, String keyword,Long areaId);
    AvailableSpotResponse getAvailableById(Long id);
    SpotResponse create(SpotRequest spotRequest);
    SpotResponse update(Long id,SpotUpdateRequest spotRequest);
    SpotResponse changeStatus(Long id, ChangeStatusRequest request);
    void delete(Long id);
}
