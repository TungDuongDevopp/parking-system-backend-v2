package com.parkingsystem.modules.staff.entity;


import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.basemodel.SoftDeletable;
import com.parkingsystem.modules.ocrresult.entity.OcrResult;
import com.parkingsystem.modules.parkingsession.entity.ParkingSession;
import com.parkingsystem.modules.staff.entity.enumerate.StaffStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "staffs")

@Getter
@Setter
@NoArgsConstructor
public class Staff  extends AuditableEntity implements SoftDeletable {
    @NotBlank(message = "name can not be null")
    @Column(nullable = false,length = 100)
    private String name;

    @NotBlank(message = "email can not be null")
    @Column(nullable = false,length = 255)
    @Email(message = "Invalid email format")
    private String email;

    @Column(length = 20)
    private String phone;

    @NotNull(message = "Gender can not be null")
    private Boolean gender;

    @Column(length = 255)
    private String address;

    @Column(nullable = false)
    @NotNull(message = "Hired Date can not be null")
    private LocalDate hiredDate;

    private LocalDate dateOfBirth;

    @NotNull(message = "Staff status can not be null")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StaffStatus status;

    @Column(name = "removed_at")
    private Instant removedAt;

    @Column(name = "removed_by")
    private Long removedBy;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @OneToMany(mappedBy = "checkInStaff")
    private List<ParkingSession> checkInSessions;

    @OneToMany(mappedBy = "checkOutStaff")
    private List<ParkingSession> checkOutSessions;

    @OneToMany(mappedBy = "reviewedBy")
    private List<OcrResult> ocrResults = new ArrayList<>();
}
