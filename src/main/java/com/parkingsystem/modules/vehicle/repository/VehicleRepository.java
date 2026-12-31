package com.parkingsystem.modules.vehicle.repository;

import com.parkingsystem.modules.vehicle.entity.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VehicleRepository  extends JpaRepository<Vehicle, Long>, JpaSpecificationExecutor<Vehicle> {

    @Override
    @EntityGraph(attributePaths = "customer")
    Page<Vehicle> findAll(Specification<Vehicle> spec,Pageable pageable);

    @EntityGraph(attributePaths = "customer")
    Optional<Vehicle> findByIdAndRemovedAtIsNull(Long id);

    boolean existsByLicensePlateAndRemovedAtIsNull(String licensePlate);
    boolean existsByLicensePlateAndIdNotAndRemovedAtIsNull(String licensePlate,Long id);

}
