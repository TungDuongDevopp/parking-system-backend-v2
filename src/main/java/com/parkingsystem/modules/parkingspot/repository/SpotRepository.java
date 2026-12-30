package com.parkingsystem.modules.parkingspot.repository;

import com.parkingsystem.modules.parkingspot.entity.ParkingSpot;
import com.parkingsystem.modules.parkingspot.specification.SpotSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SpotRepository extends JpaRepository<ParkingSpot, Long>, JpaSpecificationExecutor<ParkingSpot> {
     boolean existsBySpotCodeAndParkingAreaIdAndRemovedAtIsNull(String spotCode, Long areaId);
    boolean existsBySpotCodeAndParkingAreaIdAndIdNotAndRemovedAtIsNull(String spotCode, Long areaId, Long id);
    boolean existsByParkingAreaIdAndRemovedAtIsNull(Long id);
    @Override
    @EntityGraph(attributePaths = "parkingArea")
    Page<ParkingSpot> findAll(Specification<ParkingSpot> spec, Pageable pageable);

    List<ParkingSpot> findAllByParkingAreaIdAndRemovedAtIsNull(Long id);
    @EntityGraph(attributePaths = "parkingArea")
    Optional<ParkingSpot> findByIdAndRemovedAtIsNull(Long id);

    int countByParkingAreaIdAndRemovedAtIsNull(Long id);
}
