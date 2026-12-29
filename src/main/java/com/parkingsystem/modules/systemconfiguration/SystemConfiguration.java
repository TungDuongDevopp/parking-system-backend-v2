package com.parkingsystem.modules.systemconfiguration;

import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.basemodel.BaseEntity;
import com.parkingsystem.modules.basemodel.SoftDeletable;
import com.parkingsystem.modules.systemconfiguration.enumerate.ConfigDataType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "system_configuration")
@Getter @Setter
@NoArgsConstructor
public class SystemConfiguration extends AuditableEntity implements SoftDeletable {

    @Column(nullable = false, length = 100, name = "config_key")
    @NotBlank(message = "Config key can not be blank")
    private String configKey;

    @Column(name = "config_value", nullable = false, columnDefinition = "NVARCHAR(MAX)")
    @NotBlank(message = "Config value can not be blank")
    private String configValue;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String description;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Config data type can not be null")
    @Column(nullable = false, length = 20, name = "config_data_type")
    private ConfigDataType dataType;

    @Column(name = "removed_at")
    private Instant removedAt;

    @Column(name = "removed_by")
    private Long removedBy;
}
