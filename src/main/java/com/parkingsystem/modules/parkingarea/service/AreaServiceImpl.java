package com.parkingsystem.modules.parkingarea.service;

import com.parkingsystem.common.exception.InvalidRequestException;
import com.parkingsystem.common.exception.ResourceNotFoundException;
import com.parkingsystem.modules.parkingarea.dto.request.AreaFilterRequest;
import com.parkingsystem.modules.parkingarea.dto.request.AreaRequest;
import com.parkingsystem.modules.parkingarea.dto.request.AreaUpdateRequest;
import com.parkingsystem.modules.parkingarea.dto.request.ChangeStatusRequest;
import com.parkingsystem.modules.parkingarea.dto.response.AreaResponse;
import com.parkingsystem.modules.parkingarea.entity.ParkingArea;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import com.parkingsystem.modules.parkingarea.mapper.AreaMapper;
import com.parkingsystem.modules.parkingarea.repository.AreaRepository;
import com.parkingsystem.modules.parkingarea.specification.AreaSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class AreaServiceImpl implements AreaService {
    private final AreaRepository areaRepository;
    private final AreaMapper areaMapper;
    private final AuditorAware<Long> auditorAware;
    @Transactional(readOnly = true)
    @Override
    public AreaResponse getById(Long id) {
        return areaMapper.toResponse(findNonDeletedAreaByIdOrThrow(id));
    }

    @Override
    public AreaResponse create(AreaRequest request) {
        return null;
    }

    @Override
    public AreaResponse update(Long id, AreaUpdateRequest request) {
        return null;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        ParkingArea parkingArea = findNonDeletedAreaByIdOrThrow(id);
        if(parkingArea.getStatus() == ParkingAreaStatus.ACTIVE){
            throw new InvalidRequestException("Can delete while the parking area is active");
        }
        Long currentAuditor = auditorAware.getCurrentAuditor().orElse(null);
        parkingArea.softDelete(currentAuditor);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AreaResponse> getAll(Pageable pageable, AreaFilterRequest request) {
        Specification<ParkingArea> spec = AreaSpecification.notDeleted();
        if (request != null) {
            if (request.minCapacity() != null && request.maxCapacity() != null
                    && request.minCapacity() > request.maxCapacity()) {
                throw new InvalidRequestException("Min capacity cannot be greater than max capacity");
            }
            if (request.minCurrentOccupancy() != null && request.maxCurrentOccupancy() != null
                    && request.minCurrentOccupancy() > request.maxCurrentOccupancy()) {
                throw new InvalidRequestException("Min current occupancy cannot be greater than max current occupancy");
            }
            spec = spec
                    .and(AreaSpecification.hasKeyword(request.keyword()))
                    .and(AreaSpecification.hasStatus(request.status()))
                    .and(AreaSpecification.hasParkingMode(request.parkingMode()))
                    .and(AreaSpecification.hasVehicleType(request.vehicleType()))
                    .and(AreaSpecification.hasCapacityRange(request.minCapacity(), request.maxCapacity()))
                    .and(AreaSpecification.hasCurrentOccupancy(request.minCurrentOccupancy(), request.maxCurrentOccupancy()));
        }
        return areaRepository.findAll(spec, pageable).map(areaMapper::toResponse);
    }

    @Override
    @Transactional
    public AreaResponse changeStatus(ChangeStatusRequest request) {
        ParkingArea parkingArea = findNonDeletedAreaByIdOrThrow(request.id());
        if(parkingArea.getCurrentOccupancy() > 0 && request.status() == ParkingAreaStatus.INACTIVE){
            throw new InvalidRequestException("Cannot deactivate because it is currently using.");
        }
        parkingArea.setStatus(request.status());
        return areaMapper.toResponse(areaRepository.save(parkingArea));
    }

    private ParkingArea findNonDeletedAreaByIdOrThrow(Long id) {
        return areaRepository.findByIdAndRemovedAtIsNull(id).orElseThrow(()-> new ResourceNotFoundException("Parking area not found with id " + id));
    }
}
