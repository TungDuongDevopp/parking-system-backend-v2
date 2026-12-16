package com.parkingsystem.modules.subscription.entity;


import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.customer.entity.Customer;
import com.parkingsystem.modules.parkingsession.entity.ParkingSession;
import com.parkingsystem.modules.payment.entity.Payment;
import com.parkingsystem.modules.quotation.entity.Quotation;
import com.parkingsystem.modules.subscription.entity.enumerate.SubscriptionStatus;
import com.parkingsystem.modules.subscriptionplate.entity.SubscriptionPlate;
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
@Table(name = "subscriptions")
@Getter
@Setter
@NoArgsConstructor
public class Subscription extends AuditableEntity {

    @NotNull(message = "Total amount can not be null")
    @Column(name = "total_amount", nullable = false,precision=10, scale=2)
    @Positive(message = "Total amount must greater than zero")
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Sub status can not be null")
    @Column(nullable = false)
    private SubscriptionStatus status;

    @Column(name = "has_replaced_plate", nullable = false)
    private boolean hasReplacedPlate;

    @NotNull(message = "Start time can not be null")
    @Column(name = "start_time", nullable = false)
    private Instant startTime;

    @NotNull(message = "End time can not be null")
    @Column(name = "end_time", nullable = false)
    private Instant endTime;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "quotation_id", nullable = false)
    private Quotation quotation;

    @OneToMany(mappedBy = "subscription")
    private List<SubscriptionPlate> subscriptionPlates = new ArrayList<>();

    @OneToMany(mappedBy = "subscription")
    private List<Payment> payments = new ArrayList<>();

    @OneToMany(mappedBy = "subscription")
    private List<ParkingSession> parkingSessions = new ArrayList<>();
}
