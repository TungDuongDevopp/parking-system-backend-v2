package com.parkingsystem.modules.reservation.entity;

import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.customer.entity.Customer;
import com.parkingsystem.modules.parkingarea.entity.ParkingArea;
import com.parkingsystem.modules.parkingspot.entity.ParkingSpot;
import com.parkingsystem.modules.reservation.entity.enumerate.ReservationStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "reservations")
@Getter
@Setter
@NoArgsConstructor
public class Reservation extends AuditableEntity {
    @Column(name = "reserved_at", nullable = false)
    @NotNull(message = "reserved can not be null")
    private Instant reservedAt;

    @Column(name = "expire_at", nullable = false)
    @NotNull(message = "expireAt can not be null")
    private Instant expireAt;

    @Column(length = 20)
    private String contactPhone;

    @Column(length = 255,nullable = false)
    @NotBlank(message = "Contact email can not be null")
    @Email(message = "Invalid email format")
    private String contactEmail;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Reservation can not be null")
    @Column(nullable = false)
    private ReservationStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parking_area_id",nullable = false)
    private ParkingArea parkingArea;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_spot_id")
    private ParkingSpot parkingSpot;
}
