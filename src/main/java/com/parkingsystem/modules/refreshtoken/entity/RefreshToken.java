package com.parkingsystem.modules.refreshtoken.entity;

import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.basemodel.BaseEntity;
import com.parkingsystem.modules.basemodel.SoftDeletable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
@Getter @Setter
@NoArgsConstructor
public class RefreshToken  extends BaseEntity implements SoftDeletable {
    @NotNull(message = "Token can not be null")
    @Column(nullable = false,name = "token_hash",length = 200)
    private String tokenHash;

    @NotNull(message = "Expires at can not be null")
    @Column(name = "expires_at",nullable = false)
    private Instant expiresAt;

    @Column(name = "removed_at")
    private Instant removedAt;

    @Column(name = "removed_by")
    private Long removedBy;

    @Column(name = "device_info",length = 500)
    private String deviceInfo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

}
