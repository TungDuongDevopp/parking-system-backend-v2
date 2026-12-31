package com.parkingsystem.modules.vehicle.entity;

import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.basemodel.SoftDeletable;
import com.parkingsystem.modules.customer.entity.Customer;
import com.parkingsystem.modules.subscription.entity.Subscription;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "vehicles")
@Getter @Setter
@NoArgsConstructor
public class Vehicle extends AuditableEntity implements SoftDeletable {

    @Column(name = "license_plate", nullable = false, length = 20)
    @NotBlank(message = "License can not be blank!")
    private String licensePlate;

    @NotNull(message = "Vehicle type can not be null!")
    @Column(nullable = false, name = "vehicle_type")
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;

    @Column(length = 100)
    private String brand;

    @Column(length = 50,nullable = false)
    @NotBlank(message = "Color can not be blank!")
    private String color;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subscription_id")
    private Subscription subscription;

    @Column(name = "removed_at")
    private Instant removedAt;

    @Column(name = "removed_by")
    private Long removedBy;
}
