package com.parkingsystem.modules.quotation.entity;

import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.basemodel.SoftDeletable;
import com.parkingsystem.modules.parkingarea.entity.enumerate.VehicleType;
import com.parkingsystem.modules.quotation.entity.enumerate.DurationUnit;
import com.parkingsystem.modules.subscription.entity.Subscription;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="quotations")
@Getter
@Setter
@NoArgsConstructor
public class Quotation  extends AuditableEntity implements SoftDeletable {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,name = "vehicle_type")
    @NotNull(message = "Vehicle type can not be null")
    private VehicleType vehicleType;

    @Positive(message = "Duration must greater than zero")
    private int duration;

    @NotNull(message = "price can not be null")
    @Positive(message = "Price must greater than zero")
    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @NotNull(message = "Duration unit can not be null")
    @Enumerated(EnumType.STRING)
    @Column(name = "duration_unit", nullable = false)
    private DurationUnit durationUnit;

    @Column(name = "removed_at")
    private Instant removedAt;

    @Column(name = "removed_by")
    private Long removedBy;

    @OneToMany(mappedBy = "quotation")
    private List<Subscription> subscriptions = new ArrayList<>();
}
