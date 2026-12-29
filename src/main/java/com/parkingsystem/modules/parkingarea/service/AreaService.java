package com.parkingsystem.modules.parkingarea.service;

import com.parkingsystem.modules.parkingarea.dto.request.AreaFilterRequest;
import com.parkingsystem.modules.parkingarea.dto.request.AreaRequest;
import com.parkingsystem.modules.parkingarea.dto.request.AreaUpdateRequest;
import com.parkingsystem.modules.parkingarea.dto.request.ChangeStatusRequest;
import com.parkingsystem.modules.parkingarea.dto.response.AreaResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AreaService {
    AreaResponse getById(Long id);
    AreaResponse create(AreaRequest request);
    AreaResponse update(Long id, AreaUpdateRequest request);
    void delete(Long id);
    Page<AreaResponse> getAll(Pageable pageable, AreaFilterRequest request);
    AreaResponse changeStatus(ChangeStatusRequest request);

}
