package com.parkingsystem.modules.account.repository;

import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long>, JpaSpecificationExecutor<Account> {
    @Override
    @EntityGraph(attributePaths = {"role", "avatarFile"})
    Page<Account> findAll(Specification<Account> spec, Pageable pageable);
    boolean existsByUsernameAndStatusNot(
            String username,
            AccountStatus status
    );

    @EntityGraph(attributePaths = "role")
    Optional<Account> findByUsernameAndStatusNot(String username, AccountStatus status);

    @EntityGraph(attributePaths = "role")
    Optional<Account> findByIdAndStatusNot(Long id, AccountStatus status);

    boolean existsByEmailAndStatusNot(String email, AccountStatus status);

    Optional<Account> findByEmailAndStatusNot(String email, AccountStatus status);

    boolean existsByRole_NameIgnoreCaseAndStatusNot(String roleName, AccountStatus status);
}
