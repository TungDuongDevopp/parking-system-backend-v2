package com.parkingsystem.modules.payment.entity;

import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.parkingsession.entity.ParkingSession;
import com.parkingsystem.modules.payment.entity.enumerate.PaymentMethod;
import com.parkingsystem.modules.payment.entity.enumerate.PaymentStatus;
import com.parkingsystem.modules.payment.entity.enumerate.PaymentType;
import com.parkingsystem.modules.paymenttransaction.entity.PaymentTransaction;
import com.parkingsystem.modules.subscription.entity.Subscription;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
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
@Table(name = "payments")
@Getter @Setter
@NoArgsConstructor
public class Payment  extends AuditableEntity {
    @NotBlank(message = "Payment code can not be null")
    @Column(name = "payment_code",nullable = false,length = 50)
    private String paymentCode;

    @NotNull(message = "Payment method can not be null")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "payment_method")
    private PaymentMethod paymentMethod;

    @NotNull(message = "Payment type can not be null")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "payment_type")
    private PaymentType paymentType;

    @NotNull(message = "Payment status can not be null")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "payment_status")
    private PaymentStatus paymentStatus;

    @NotNull(message = "Expected amount can not be null")
    @Positive(message = "Expected amount must greater than zero")
    @Column(nullable = false, name = "expected_amount",precision = 10,scale = 2)
    private BigDecimal expectedAmount;

    @Positive(message = "Received amount must greater than zero")
    @Column(name = "received_amount",precision = 10,scale = 2)
    private BigDecimal receivedAmount;

    @NotNull(message = "Expires at can not be null")
    @Column(nullable = false, name = "expires_at")
    private Instant expiresAt;

    @Column(name = "paid_at")
    private Instant paidAt;

    @Column(length = 500)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subscription_id")
    private Subscription subscription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_session_id")
    private ParkingSession parkingSession;

    @OneToMany(mappedBy = "payment")
    private List<PaymentTransaction> paymentTransactions = new ArrayList<>();

}
