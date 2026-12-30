package com.parkingsystem.modules.parkingspot.service;

import com.parkingsystem.common.exception.InvalidRequestException;
import com.parkingsystem.common.exception.InvalidStateTransitionException;
import com.parkingsystem.common.exception.ResourceDuplicateException;
import com.parkingsystem.common.exception.ResourceNotFoundException;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.parkingarea.entity.ParkingArea;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.parkingarea.repository.AreaRepository;
import com.parkingsystem.modules.parkingspot.dto.request.ChangeStatusRequest;
import com.parkingsystem.modules.parkingspot.dto.request.SpotFilterRequest;
import com.parkingsystem.modules.parkingspot.dto.request.SpotRequest;
import com.parkingsystem.modules.parkingspot.dto.request.SpotUpdateRequest;
import com.parkingsystem.modules.parkingspot.dto.response.AvailableSpotResponse;
import com.parkingsystem.modules.parkingspot.dto.response.SpotResponse;
import com.parkingsystem.modules.parkingspot.entity.ParkingSpot;
import com.parkingsystem.modules.parkingspot.entity.enumerate.ParkingSpotStatus;
import com.parkingsystem.modules.parkingspot.mapper.SpotMapper;
import com.parkingsystem.modules.parkingspot.repository.SpotRepository;
import com.parkingsystem.modules.parkingspot.specification.SpotSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SpotServiceImpl implements SpotService {
    private final SpotRepository spotRepository;
    private final AreaRepository areaRepository;
    private final SpotMapper spotMapper;
    private final AuditorAware<Long> auditorAware;
    @Override
    @Transactional(readOnly = true)
    public Page<SpotResponse> getAll(Pageable pageable, SpotFilterRequest request) {
        Specification<ParkingSpot> spec = SpotSpecification.notDeleted();
        if(request != null){
          if(request.areaId() != null){
              existAreaNonDeleteByIdOrThrow(request.areaId());
          }
          spec = spec
                  .and(buildCommonFilterSpec(request.keyword(),request.areaId(),request.status()));
        }
        return spotRepository.findAll(spec,pageable).map(spotMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public SpotResponse getById(Long id) {
        return spotMapper.toResponse(findNonDeleteSpotByIdOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AvailableSpotResponse> getAllAvailable(Pageable pageable, String keyword,Long areaId) {

        Specification<ParkingSpot> spec = SpotSpecification.notDeleted();
        if(areaId != null) {
            existAreaActiveAndNonDeleteByIdOrThrow(areaId);
        }
        spec = spec
                .and(buildCommonFilterSpec(keyword,areaId,ParkingSpotStatus.AVAILABLE))
                .and(SpotSpecification.hasActiveArea());
        return spotRepository.findAll(spec,pageable).map(spotMapper::toAvailableResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public AvailableSpotResponse getAvailableById(Long id) {
        ParkingSpot spot = findSpotNotInUseByIdOrThrow(id);
        if(spot.getStatus() ==  ParkingSpotStatus.UNAVAILABLE){
            throw new ResourceNotFoundException("Spot not found with id " + id);
        }
        existAreaActiveAndNonDeleteByIdOrThrow(spot.getParkingArea().getId());
        return spotMapper.toAvailableResponse(spot);
    }

    @Override
    @Transactional
    public SpotResponse create(SpotRequest spotRequest) {
        ParkingArea area = findAreaNonDeleteByIdOrThrow(spotRequest.areaId());
        if(area.getParkingMode() != ParkingMode.INDIVIDUAL){
            throw new InvalidRequestException("Parking Mode not supported");
        }
        int numOfSpotInArea = spotRepository.countByParkingAreaIdAndRemovedAtIsNull(area.getId());
        if(area.getCapacity() <= numOfSpotInArea){
            throw new InvalidRequestException("Capacity not enough");
        }
        String normalizedCode = StringUtils.normalizeUpper(spotRequest.spotCode()).replace(" ", "-");
        if(spotRepository.existsBySpotCodeAndParkingAreaIdAndRemovedAtIsNull(normalizedCode,area.getId())){
            throw new ResourceDuplicateException("Spot code duplicated");
        }
        ParkingSpot spot = spotMapper.toEntity(spotRequest);
        spot.setParkingArea(area);
        spot.setSpotCode(normalizedCode);
        spot.setStatus(ParkingSpotStatus.AVAILABLE);
        return  spotMapper.toResponse(spotRepository.save(spot));
    }

    @Override
    @Transactional
    public SpotResponse update(Long id, SpotUpdateRequest spotRequest) {
        ParkingSpot spot = findSpotNotInUseByIdOrThrow(id);
        if(spotRequest.spotCode() != null){
            String normalizedCode = StringUtils.normalizeUpper(spotRequest.spotCode()).replace(" ", "_");
            if(!spot.getSpotCode().equals(normalizedCode)
                    && spotRepository.existsBySpotCodeAndParkingAreaIdAndIdNotAndRemovedAtIsNull(normalizedCode,spot.getParkingArea().getId(),spot.getId())){
                throw new ResourceDuplicateException("Spot code duplicated");
            }
            spot.setSpotCode(normalizedCode);
        }
        return spotMapper.toResponse(spotRepository.save(spot));
    }

    @Override
    @Transactional
    public SpotResponse changeStatus(Long id, ChangeStatusRequest request) {
        ParkingSpot parkingSpot = findSpotNotInUseByIdOrThrow(id);
        if(request.status() == ParkingSpotStatus.RESERVED ||  request.status() == ParkingSpotStatus.OCCUPIED){
            throw new InvalidRequestException("The status cannot be changed manually.");
        }
        if(parkingSpot.getStatus() != request.status()){
            parkingSpot.setStatus(request.status());
        }
        return spotMapper.toResponse(parkingSpot);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        ParkingSpot parkingSpot = findSpotNotInUseByIdOrThrow(id);
        Long currentAccount = auditorAware.getCurrentAuditor().orElse(null);
        parkingSpot.softDelete(currentAccount);
    }

    //======================================================== HELPER ==================================================

    private ParkingSpot findNonDeleteSpotByIdOrThrow(Long id) {
        return spotRepository.findByIdAndRemovedAtIsNull(id).orElseThrow(()->new ResourceNotFoundException("Spot not found with id " + id));
    }

    private ParkingSpot findSpotNotInUseByIdOrThrow(Long id) {
        ParkingSpot parkingSpot = findNonDeleteSpotByIdOrThrow(id);
        if(parkingSpot.getStatus() == ParkingSpotStatus.OCCUPIED || parkingSpot.getStatus() == ParkingSpotStatus.RESERVED) {
            throw new InvalidStateTransitionException("Cannot modify while the spot is in use");
        }
        return parkingSpot;
    }

    private ParkingArea findAreaNonDeleteByIdOrThrow(Long areaId) {
        return areaRepository.findByIdAndRemovedAtIsNull(areaId).orElseThrow(()-> new ResourceNotFoundException("Area not found with id " + areaId));
    }

    private void existAreaNonDeleteByIdOrThrow(Long id){
        if(!areaRepository.existsByIdAndRemovedAtIsNull(id)){
            throw new ResourceNotFoundException("Area not found with id " + id);
        }
    }

    private void existAreaActiveAndNonDeleteByIdOrThrow(Long id){
        if(!areaRepository.existsByIdAndStatusAndRemovedAtIsNull(id, ParkingAreaStatus.ACTIVE)){
            throw new ResourceNotFoundException("Area not found with id " + id);
        }
    }

    private Specification<ParkingSpot> buildCommonFilterSpec(String keyword, Long areaId, ParkingSpotStatus status) {
        return SpotSpecification.hasKeyword(keyword)
                .and(SpotSpecification.hasStatus(status))
                .and(SpotSpecification.hasAreaId(areaId));

    }
}
