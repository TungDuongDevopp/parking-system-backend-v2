package com.parkingsystem.modules.parkingsession.entity;

import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.customer.entity.Customer;
import com.parkingsystem.modules.parkingarea.entity.ParkingArea;
import com.parkingsystem.modules.parkingsessionimage.entity.ParkingSessionImage;
import com.parkingsystem.modules.parkingspot.entity.ParkingSpot;
import com.parkingsystem.modules.payment.entity.Payment;
import com.parkingsystem.modules.reservation.entity.Reservation;
import com.parkingsystem.modules.staff.entity.Staff;
import com.parkingsystem.modules.subscription.entity.Subscription;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "parking_sessions")
@Getter
@Setter
@NoArgsConstructor
public class ParkingSession extends AuditableEntity {
    @Column(name = "ticket_code", nullable = false,length = 30)
    @NotBlank(message = "Ticket code can not be null")
    private String ticketCode;

    @Column(name = "entry_time",nullable = false)
    @NotNull(message = "entryTime can not be null")
    private Instant entryTime;

    @Column(name = "exit_time")
    private Instant exitTime;

    @Column(nullable = false, length = 20)
    @NotBlank(message = "Plate can not be null")
    private String plate;

    @PositiveOrZero(message = "Fee must be greater than or equal to zero")
    @Column(precision = 10, scale = 2)
    private BigDecimal fee;

    @Positive(message = "Hourly rate must be greater than zero")
    @NotNull(message = "Hourly can not be null")
    @Column(name ="hourly_rate", nullable = false, precision = 10, scale = 2)
    private BigDecimal hourlyRate;

    @Positive(message = "Daily rate must be greater than zero")
    @NotNull(message = "Daily can not be null")
    @Column(name ="daily_rate", nullable = false, precision = 10, scale = 2)
    private BigDecimal dailyRate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parking_area_id", nullable = false)
    private ParkingArea parkingArea;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_spot_id")
    private ParkingSpot parkingSpot;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "check_in_staff_id", nullable = false)
    private Staff checkInStaff;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "check_out_staff_id")
    private Staff checkOutStaff;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subscription_id")
    private Subscription subscription;

    @OneToMany(mappedBy = "parkingSession")
    private List<ParkingSessionImage> images = new ArrayList<>();

    @OneToMany(mappedBy = "parkingSession")
    private List<Payment> payments = new ArrayList<>();
}
