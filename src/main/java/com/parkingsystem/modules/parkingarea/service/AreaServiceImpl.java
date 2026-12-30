package com.parkingsystem.modules.parkingarea.service;

import com.parkingsystem.common.exception.InvalidRequestException;
import com.parkingsystem.common.exception.InvalidStateTransitionException;
import com.parkingsystem.common.exception.ResourceDuplicateException;
import com.parkingsystem.common.exception.ResourceNotFoundException;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.parkingarea.dto.request.*;
import com.parkingsystem.modules.parkingarea.dto.response.AreaResponse;
import com.parkingsystem.modules.parkingarea.dto.response.AvailableAreaResponse;
import com.parkingsystem.modules.parkingarea.entity.ParkingArea;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaType;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.parkingarea.mapper.AreaMapper;
import com.parkingsystem.modules.parkingarea.repository.AreaRepository;
import com.parkingsystem.modules.parkingarea.specification.AreaSpecification;
import com.parkingsystem.modules.parkingspot.repository.SpotRepository;
import com.parkingsystem.modules.vehicle.enumerate.VehicleType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;


@Service
@RequiredArgsConstructor
public class AreaServiceImpl implements AreaService {
    private final AreaRepository areaRepository;
    private final SpotRepository spotRepository;
    private final AreaMapper areaMapper;
    private final AuditorAware<Long> auditorAware;

    private static final Map<ParkingMode, Set<VehicleType>> ALLOWED_PLACE = Map.of(
            ParkingMode.INDIVIDUAL, EnumSet.of(VehicleType.CAR),
            ParkingMode.CAPACITY, EnumSet.of(VehicleType.BICYCLE, VehicleType.MOTORCYCLE, VehicleType.ELECTRIC_BICYCLE, VehicleType.ELECTRIC_MOTORCYCLE)
    );

    @Override
    @Transactional(readOnly = true)
    public Page<AreaResponse> getAll(Pageable pageable, AreaFilterRequest request) {
        Specification<ParkingArea> spec = AreaSpecification.notDeleted();
        if (request != null) {
            spec = spec.and(buildCommonFilterSpec(
                    request.keyword(),
                    request.minCapacity(),
                    request.maxCapacity(),
                    request.minCurrentOccupancy(),
                    request.maxCurrentOccupancy(),
                    request.parkingMode(),
                    request.vehicleType(),
                    request.areaType()
            )).and(AreaSpecification.hasStatus(request.status()));
        }
        return areaRepository.findAll(spec, pageable).map(areaMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AvailableAreaResponse> getAllAvailable(Pageable pageable, AvailableAreaFilterRequest request) {
        Specification<ParkingArea> spec = AreaSpecification.notDeleted()
                .and(AreaSpecification.hasStatus(ParkingAreaStatus.ACTIVE));
        if (request != null) {
            spec = spec.and(buildCommonFilterSpec(
                    request.keyword(),
                    request.minCapacity(),
                    request.maxCapacity(),
                    request.minCurrentOccupancy(),
                    request.maxCurrentOccupancy(),
                    request.parkingMode(),
                    request.vehicleType(),
                    request.areaType()
            ));
        }
        return areaRepository.findAll(spec, pageable).map(areaMapper::toAvailableResponse);
    }

    @Transactional(readOnly = true)
    @Override
    public AreaResponse getById(Long id) {
        return areaMapper.toResponse(findNonDeletedAreaByIdOrThrow(id));
    }

    @Transactional(readOnly = true)
    @Override
    public AvailableAreaResponse getAvailableById(Long id) {
        ParkingArea area = areaRepository.findByIdAndStatusAndRemovedAtIsNull(id, ParkingAreaStatus.ACTIVE)
                .orElseThrow(() -> new ResourceNotFoundException("Parking area not found with id " + id));
        return areaMapper.toAvailableResponse(area);
    }

    @Override
    @Transactional
    public AreaResponse create(AreaRequest request) {
        String normalizedCode = StringUtils.normalizeUpper(request.parkingCode()).replace(" ", "_");
        if(areaRepository.existsByParkingCodeAndRemovedAtIsNull(normalizedCode)) {
            throw new ResourceDuplicateException("Parking code already exists");
        }
        checkMisMatchParkingModeAndVehicleType(request.vehicleType(), request.parkingMode());
        String normalizedName = StringUtils.normalizeFullName(request.name());
        ParkingArea area = areaMapper.toEntity(request);
        area.setParkingCode(normalizedCode);
        area.setName(normalizedName);
        area.setStatus(ParkingAreaStatus.ACTIVE);
        return areaMapper.toResponse(areaRepository.save(area));
    }

    @Override
    @Transactional
    public AreaResponse updateInfo(Long id, AreaUpdateInfoRequest request) {
        ParkingArea existingParkingArea = findNonDeletedAreaByIdOrThrow(id);
        if(request.parkingCode() != null) {
            String normalizedCode = StringUtils.normalizeUpper(request.parkingCode()).replace(" ", "_");
            if(!normalizedCode.equals(existingParkingArea.getParkingCode()) && areaRepository.existsByParkingCodeAndIdNotAndRemovedAtIsNull(normalizedCode,id)) {
                throw new ResourceDuplicateException("Parking code already exists");
            }
            existingParkingArea.setParkingCode(normalizedCode);
        }
        if(request.name() != null) {
            String normalizedName = StringUtils.normalizeFullName(request.name());
            existingParkingArea.setName(normalizedName);
        }
        if(request.location() != null) {
            existingParkingArea.setLocation(request.location());
        }
        if(request.description() != null) {
            String normalizedDescription = StringUtils.trimToNull(request.description());
            existingParkingArea.setDescription(normalizedDescription);
        }
        return areaMapper.toResponse(areaRepository.save(existingParkingArea));
    }

    @Override
    @Transactional
    public AreaResponse updateConfig(Long id, AreaUpdateConfigRequest request) {
        ParkingArea existingParkingArea = findNonDeletedAreaByIdOrThrow(id);
        VehicleType currentVehicleType = existingParkingArea.getVehicleType();
        ParkingMode currentParkingMode = existingParkingArea.getParkingMode();
        if(existingParkingArea.getCurrentOccupancy() > 0) {
            throw new InvalidStateTransitionException("Configuration cannot be changed because the area is currently in use");
        }
        if(request.capacity() != null) {
            existingParkingArea.setCapacity(request.capacity());
        }
        if(request.areaType() != null) {
            existingParkingArea.setAreaType(request.areaType());
        }
        if (request.parkingMode() != null || request.vehicleType() != null) {
            ParkingMode targetMode = request.parkingMode() != null
                    ? request.parkingMode() : currentParkingMode;
            VehicleType targetVehicle = request.vehicleType() != null
                    ? request.vehicleType() : currentVehicleType;
            checkMisMatchParkingModeAndVehicleType(targetVehicle, targetMode);
            existingParkingArea.setParkingMode(targetMode);
            existingParkingArea.setVehicleType(targetVehicle);
        }
        return areaMapper.toResponse(areaRepository.save(existingParkingArea));
    }

    @Override
    @Transactional
    public AreaResponse changeStatus(Long id, ChangeStatusRequest request) {
        ParkingArea parkingArea = findNonDeletedAreaByIdOrThrow(id);
        if(parkingArea.getCurrentOccupancy() > 0){
            throw new InvalidStateTransitionException("Cannot deactivate because it is currently using.");
        }
        if(parkingArea.getStatus() != request.status()){
            parkingArea.setStatus(request.status());
        }

        return areaMapper.toResponse(areaRepository.save(parkingArea));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        ParkingArea parkingArea = findNonDeletedAreaByIdOrThrow(id);
        if(parkingArea.getStatus() == ParkingAreaStatus.ACTIVE){
            throw new InvalidRequestException("Cannot delete while the parking area is active");
        }
        if(spotRepository.existsByParkingAreaIdAndRemovedAtIsNull(parkingArea.getId())) {
            throw new InvalidRequestException("Cannot delete while the parking area has spots");
        }
        Long currentAuditor = auditorAware.getCurrentAuditor().orElse(null);
        parkingArea.softDelete(currentAuditor);
    }


//======================================================== HELPER ==============================================

    private Specification<ParkingArea> buildCommonFilterSpec(
            String keyword,
            Integer minCapacity,
            Integer maxCapacity,
            Integer minCurrentOccupancy,
            Integer maxCurrentOccupancy,
            ParkingMode parkingMode,
            VehicleType vehicleType,
            ParkingAreaType areaType
    ) {
        if (minCapacity != null && maxCapacity != null && minCapacity > maxCapacity) {
            throw new InvalidRequestException("Min capacity cannot be greater than max capacity");
        }
        if (minCurrentOccupancy != null && maxCurrentOccupancy != null && minCurrentOccupancy > maxCurrentOccupancy) {
            throw new InvalidRequestException("Min current occupancy cannot be greater than max current occupancy");
        }
        return AreaSpecification.hasKeyword(keyword)
                .and(AreaSpecification.hasParkingMode(parkingMode))
                .and(AreaSpecification.hasVehicleType(vehicleType))
                .and(AreaSpecification.hasAreaType(areaType))
                .and(AreaSpecification.hasCapacityRange(minCapacity, maxCapacity))
                .and(AreaSpecification.hasCurrentOccupancy(minCurrentOccupancy, maxCurrentOccupancy));
    }


    private ParkingArea findNonDeletedAreaByIdOrThrow(Long id) {
        return areaRepository.findByIdAndRemovedAtIsNull(id).orElseThrow(()-> new ResourceNotFoundException("Parking area not found with id " + id));
    }

    private void checkMisMatchParkingModeAndVehicleType(VehicleType vehicleType, ParkingMode parkingMode) {
        Set<VehicleType> allowedTargets = ALLOWED_PLACE.get(parkingMode);
        if(allowedTargets == null || !allowedTargets.contains(vehicleType)) {
            throw new InvalidRequestException("Vehicle unsuitable for the parking space");
        }
    }
}
