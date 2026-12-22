package com.parkingsystem.modules.refreshtoken.repository;


import com.parkingsystem.modules.refreshtoken.entity.RefreshToken;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    @EntityGraph(attributePaths = {"account", "account.role"})
    Optional<RefreshToken> findByTokenHashAndRemovedAtIsNull(String tokenHash);
    Optional<RefreshToken> findByTokenHash(String tokenHash);
    boolean existsByTokenHashAndRemovedAtIsNull(String tokenHash);
    @Modifying
    @Query("UPDATE RefreshToken r SET r.removedAt = :now, r.removedBy = :removedBy " +
            "WHERE r.account.id = :accountId AND r.removedAt IS NULL")
    void revokeAllByAccountId(@Param("accountId") Long accountId,
                             @Param("removedBy") Long removedBy,
                             @Param("now") Instant now);


    @Modifying
    @Query("UPDATE RefreshToken r SET r.removedAt = :now, r.removedBy = :removedBy " +
            "WHERE r.id = :id AND r.account.id = :accountId AND r.removedAt IS NULL")
    int revokeByIdAndAccountId(@Param("id") Long id,
                               @Param("accountId") Long accountId,
                               @Param("removedBy") Long removedBy,
                               @Param("now") Instant now);

}
