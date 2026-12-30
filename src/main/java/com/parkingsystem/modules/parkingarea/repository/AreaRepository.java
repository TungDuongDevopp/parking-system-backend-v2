package com.parkingsystem.modules.parkingarea.repository;

import com.parkingsystem.modules.parkingarea.entity.ParkingArea;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface AreaRepository  extends JpaRepository<ParkingArea, Long>,
        JpaSpecificationExecutor<ParkingArea> {
    Optional<ParkingArea> findByIdAndRemovedAtIsNull(Long id);

    Optional<ParkingArea> findByIdAndStatusAndRemovedAtIsNull(Long id, ParkingAreaStatus status);

    boolean existsByParkingCodeAndRemovedAtIsNull(String parkingCode);

    boolean existsByParkingCodeAndIdNotAndRemovedAtIsNull(String parkingCode, Long id);

    boolean existsByIdAndRemovedAtIsNull(Long id);

    boolean existsByIdAndStatusAndRemovedAtIsNull(Long id, ParkingAreaStatus status);
}
