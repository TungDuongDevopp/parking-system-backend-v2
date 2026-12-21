package com.parkingsystem.modules.role.entity;

import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.basemodel.SoftDeletable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;


@Getter @Setter
@NoArgsConstructor
@Entity
@Table(name = "roles")
public class Role extends AuditableEntity implements SoftDeletable {

    @NotBlank(message = "Role name cannot be blank")
    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(name = "removed_at")
    private Instant removedAt;

    @Column(name = "removed_by")
    private Long removedBy;

    @OneToMany(mappedBy = "role")
    private List<Account> accounts = new ArrayList<>();
}
