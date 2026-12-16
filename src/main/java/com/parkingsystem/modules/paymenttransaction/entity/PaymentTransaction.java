package com.parkingsystem.modules.paymenttransaction.entity;

import com.parkingsystem.modules.basemodel.BaseEntity;
import com.parkingsystem.modules.payment.entity.Payment;
import com.parkingsystem.modules.paymenttransaction.entity.enumerate.GatewayEnvironment;
import com.parkingsystem.modules.paymenttransaction.entity.enumerate.TransactionStatus;
import com.parkingsystem.modules.paymenttransaction.entity.enumerate.TransactionType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "payment_transactions")
@Getter @Setter
@NoArgsConstructor
public class PaymentTransaction extends BaseEntity {
    @NotBlank(message = "Transaction code can not be null")
    @Column(name = "transaction_code",nullable = false,length = 100)
    private String transactionCode;

    @NotNull(message = "Amount can not be null")
    @Column(nullable = false, precision = 10, scale = 2)
    @Positive(message = "Amount must greater than zero")
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Transaction type can not be null")
    @Column(name = "transaction_type",nullable = false)
    private TransactionType transactionType;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Transaction status can not be null")
    @Column(name = "transaction_status", nullable = false)
    private TransactionStatus status;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Gateway environment can not be null")
    @Column(nullable = false,name = "gateway_environment")
    private GatewayEnvironment  gatewayEnvironment;

    @NotBlank(message = "Gateway can not be null")
    @Column(nullable = false)
    private String gateway;

    @Column(name = "gateway_no", length = 200)
    private String gatewayNo;

    @Column(name = "transaction_time")
    private Instant transactionTime;

    @Column(name = "response_code",length = 255)
    private String responseCode;

    @ManyToOne(fetch =  FetchType.LAZY,optional = false)
    @JoinColumn(name = "payment_id", nullable = false)
    private Payment payment;
}
