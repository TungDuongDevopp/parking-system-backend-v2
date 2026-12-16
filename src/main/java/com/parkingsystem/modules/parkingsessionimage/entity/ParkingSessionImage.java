package com.parkingsystem.modules.parkingsessionimage.entity;

import com.parkingsystem.modules.basemodel.BaseEntity;
import com.parkingsystem.modules.ocrresult.entity.OcrResult;
import com.parkingsystem.modules.parkingsession.entity.ParkingSession;
import com.parkingsystem.modules.parkingsessionimage.entity.enumerate.ParkingSessionType;
import com.parkingsystem.modules.storedfile.entity.StoreFile;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="parking_session_images")
@Getter
@Setter
@NoArgsConstructor
public class ParkingSessionImage extends BaseEntity {
    @NotNull(message = "Parking session type can not be null")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "parking_session_type")
    private ParkingSessionType parkingSessionType;

    @Column(nullable = false, name = "captured_at")
    @NotNull(message = "Captured at can not be null")
    private Instant capturedAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parking_session_id", nullable = false)
    private ParkingSession parkingSession;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "stored_file_id", nullable = false)
    private StoreFile storedFile;

    @OneToMany(mappedBy = "parkingSessionImage")
    private List<OcrResult> ocrResults = new ArrayList<>();
}
