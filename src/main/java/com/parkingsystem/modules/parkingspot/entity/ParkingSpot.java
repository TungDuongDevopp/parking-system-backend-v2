package com.parkingsystem.modules.parkingspot.entity;

import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.basemodel.SoftDeletable;
import com.parkingsystem.modules.parkingarea.entity.ParkingArea;
import com.parkingsystem.modules.parkingsession.entity.ParkingSession;
import com.parkingsystem.modules.parkingspot.entity.enumerate.ParkingSpotStatus;
import com.parkingsystem.modules.reservation.entity.Reservation;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "parking_spots")
@Getter @Setter
@NoArgsConstructor
public class ParkingSpot extends AuditableEntity implements SoftDeletable {

    @Column(nullable = false,length = 30)
    @NotBlank(message = "spotCode can not be null")
    private String spotCode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Spot status can not be null")
    private ParkingSpotStatus status;
    @Column(name = "removed_at")
    private Instant removedAt;

    @Column(name = "removed_by")
    private Long removedBy;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parking_area_id", nullable = false)
    private ParkingArea parkingArea;

    @OneToMany(mappedBy = "parkingSpot")
    private List<Reservation> reservations= new ArrayList<>();

    @OneToMany(mappedBy = "parkingSpot")
    private List<ParkingSession> parkingSessions= new ArrayList<>();
}
