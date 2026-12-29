package com.parkingsystem.modules.parkingarea.repository;

import com.parkingsystem.modules.parkingarea.entity.ParkingArea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface AreaRepository  extends JpaRepository<ParkingArea, Long>,
        JpaSpecificationExecutor<ParkingArea> {
    Optional<ParkingArea> findByIdAndRemovedAtIsNull(Long id);
}
