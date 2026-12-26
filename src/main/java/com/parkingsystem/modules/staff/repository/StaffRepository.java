package com.parkingsystem.modules.staff.repository;

import com.parkingsystem.modules.staff.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long>, JpaSpecificationExecutor<Staff> {
    Optional<Staff> findByIdAndRemovedAtIsNull(Long id);
    boolean existsByPhoneAndRemovedAtIsNull(String phone);
    boolean existsByEmailAndRemovedAtIsNull(String email);
    boolean existsByPhoneAndIdNotAndRemovedAtIsNull(String phone, Long id);
    boolean existsByEmailAndIdNotAndRemovedAtIsNull(String email, Long id);
    Optional<Staff> findByAccountIdAndRemovedAtIsNull(Long id);
    boolean existsByAccountIdAndRemovedAtIsNull(Long id);
}
