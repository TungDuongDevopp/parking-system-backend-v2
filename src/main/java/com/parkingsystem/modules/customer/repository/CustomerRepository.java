package com.parkingsystem.modules.customer.repository;

import com.parkingsystem.modules.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long>, JpaSpecificationExecutor<Customer> {
    Optional<Customer> findByIdAndRemovedAtIsNull(Long id);
    boolean existsByPhoneAndRemovedAtIsNull(String phone);
    boolean existsByEmailAndRemovedAtIsNull(String email);
    boolean existsByPhoneAndIdNotAndRemovedAtIsNull(String phone, Long id);
    boolean existsByEmailAndIdNotAndRemovedAtIsNull(String email, Long id);
    Optional<Customer> findByAccountIdAndRemovedAtIsNull(Long id);
    boolean existsByIdAndRemovedAtIsNull(Long id);
}
