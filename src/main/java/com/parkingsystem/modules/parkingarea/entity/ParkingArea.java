package com.parkingsystem.modules.parkingarea.entity;

import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.basemodel.SoftDeletable;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaStatus;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingAreaType;
import com.parkingsystem.modules.parkingarea.entity.enumerate.ParkingMode;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import com.parkingsystem.modules.parkingsession.entity.ParkingSession;
import com.parkingsystem.modules.parkingspot.entity.ParkingSpot;
import com.parkingsystem.modules.reservation.entity.Reservation;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "parking_areas")
@Getter
@Setter
@NoArgsConstructor
public class ParkingArea extends AuditableEntity implements SoftDeletable {

    @Column(name = "parking_code",nullable = false, length = 30)
    @NotBlank(message = "Parking code can not be null")
    private String parkingCode;

    @Column(nullable = false,length = 30)
    @NotBlank(message = "Area name can not be null")
    private String name;

    @PositiveOrZero(message = "Capacity must be greater than or equal to zero")
    private int capacity;

    @PositiveOrZero(message = "Current occupancy must be greater than or equal to zero")
    @Column(name = "current_occupancy")
    private int currentOccupancy;

    @Column(nullable = false,length = 255)
    @NotBlank(message = "Area location can not be null")
    private String location;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Area status can not be null")
    private ParkingAreaStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "parking_mode")
    @NotNull(message = "Parking mode can not be null")
    private ParkingMode parkingMode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "vehicle_type")
    @NotNull(message = "VehicleType can not be null")
    private VehicleType vehicleType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "area_type")
    @NotNull(message = "Area type can not be null")
    private ParkingAreaType areaType;

    @Column(name = "removed_at")
    private Instant removedAt;

    @Column(name = "removed_by")
    private Long removedBy;

    @OneToMany(mappedBy = "parkingArea")
    private List<ParkingSpot> parkingSpots = new ArrayList<>();

    @OneToMany(mappedBy = "parkingArea")
    private List<Reservation> reservations = new ArrayList<>();

    @OneToMany(mappedBy = "parkingArea")
    private List<ParkingSession> parkingSessions= new ArrayList<>();
}
