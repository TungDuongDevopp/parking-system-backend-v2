package com.parkingsystem.modules.parkingarea.service;

import com.parkingsystem.modules.parkingarea.dto.request.*;
import com.parkingsystem.modules.parkingarea.dto.response.AreaResponse;
import com.parkingsystem.modules.parkingarea.dto.response.AvailableAreaResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AreaService {
    AreaResponse getById(Long id);
    AvailableAreaResponse getAvailableById(Long id);
    AreaResponse create(AreaRequest request);
    AreaResponse updateInfo(Long id, AreaUpdateInfoRequest request);
    AreaResponse updateConfig(Long id, AreaUpdateConfigRequest request);

    void delete(Long id);
    Page<AreaResponse> getAll(Pageable pageable, AreaFilterRequest request);
    Page<AvailableAreaResponse> getAllAvailable(Pageable pageable, AvailableAreaFilterRequest request);
    AreaResponse changeStatus(Long id, ChangeStatusRequest request);

}
