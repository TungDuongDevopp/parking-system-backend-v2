package com.parkingsystem.modules.customer.entity;


import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.basemodel.SoftDeletable;
import com.parkingsystem.modules.feedback.entity.Feedback;
import com.parkingsystem.modules.parkingsession.entity.ParkingSession;
import com.parkingsystem.modules.reservation.entity.Reservation;
import com.parkingsystem.modules.subscription.entity.Subscription;
import com.parkingsystem.modules.vehicle.entity.Vehicle;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customers")
@Getter @Setter
@NoArgsConstructor
public class Customer extends AuditableEntity implements SoftDeletable {

    @NotBlank(message = "name can not be null")
    @Column(nullable = false,length = 100)
    private String name;

    @NotBlank(message = "email can not be null")
    @Column(nullable = false,length = 255)
    @Email(message = "Invalid email format")
    private String email;

    @Column(length = 20)
    private String phone;

    @Column(name = "removed_at")
    private Instant removedAt;

    @Column(name = "removed_by")
    private Long removedBy;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @OneToMany(mappedBy = "customer")
    private List<Reservation> reservations = new ArrayList<>();

    @OneToMany(mappedBy = "customer")
    private List<ParkingSession> parkingSessions = new ArrayList<>();

    @OneToMany(mappedBy = "customer")
    private List<Subscription> subscriptions = new ArrayList<>();

    @OneToMany(mappedBy = "customer")
    private List<Feedback> feedbacks = new ArrayList<>();

    @OneToMany(mappedBy = "customer")
    private List<Vehicle> vehicles = new ArrayList<>();

}
