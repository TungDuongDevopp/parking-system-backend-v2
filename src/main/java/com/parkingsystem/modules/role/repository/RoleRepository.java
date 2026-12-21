package com.parkingsystem.modules.role.repository;

import com.parkingsystem.modules.role.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long>, JpaSpecificationExecutor<Role> {
    List<Role> findAllByRemovedAtIsNull();

    Optional<Role> findByIdAndRemovedAtIsNull(Long id);

    Optional<Role> findByNameIgnoreCaseAndRemovedAtIsNull(String name);

    boolean existsByNameIgnoreCaseAndRemovedAtIsNull(String name);

    boolean existsByNameIgnoreCaseAndIdNotAndRemovedAtIsNull(String name, Long id);
}
