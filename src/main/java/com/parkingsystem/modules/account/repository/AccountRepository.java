package com.parkingsystem.modules.account.repository;

import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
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
}
