package com.parkingsystem.modules.subscriptionplate.entity;

import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.subscription.entity.Subscription;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "subscription_plates")
@Getter
@Setter
@NoArgsConstructor
public class SubscriptionPlate extends AuditableEntity {
    @NotBlank(message = "Plate can not be null")
    @Column(nullable = false,length = 20)
    private String plate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "subscription_id", nullable = false)
    private Subscription subscription;
}
