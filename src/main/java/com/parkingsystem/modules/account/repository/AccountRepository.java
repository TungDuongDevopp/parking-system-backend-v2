package com.parkingsystem.modules.account.repository;

import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    @EntityGraph(attributePaths = "role")
    Optional<Account> findByEmailAndStatusNot(String email, AccountStatus status);

    @EntityGraph(attributePaths = "role")
    @Query("""
            SELECT a FROM Account a
            WHERE a.status <> :excludedStatus
              AND (a.username = :identifier OR a.email = LOWER(:identifier))
            """)
    Optional<Account> findByUsernameOrEmailAndStatusNot(
            @Param("identifier") String identifier,
            @Param("excludedStatus") AccountStatus excludedStatus
    );

    boolean existsByRole_NameIgnoreCaseAndStatusNot(String roleName, AccountStatus status);
}
