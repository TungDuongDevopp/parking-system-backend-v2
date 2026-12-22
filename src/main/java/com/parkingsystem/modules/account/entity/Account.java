package com.parkingsystem.modules.account.entity;


import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;
import com.parkingsystem.modules.refreshtoken.entity.RefreshToken;
import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.role.entity.Role;
import com.parkingsystem.modules.storedfile.entity.StoreFile;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "accounts")
@NoArgsConstructor
@Getter
@Setter
public class Account extends AuditableEntity {

    @NotBlank(message = "Username cannot be blank")
    @Column(nullable = false, length = 30)
    private String username;

    @NotBlank(message = "Password cannot be blank")
    @Column(nullable = false, length = 100)
    private String password;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    @Column(nullable = false, length = 255)
    private String email;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Account status cannot be null")
    @Column(nullable = false)
    private AccountStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "avatar_file_id")
    private StoreFile avatarFile;

    @OneToMany(mappedBy = "account")
    private List<RefreshToken> refreshTokens = new ArrayList<>();
}