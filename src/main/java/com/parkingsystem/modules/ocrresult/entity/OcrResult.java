package com.parkingsystem.modules.ocrresult.entity;

import com.parkingsystem.modules.basemodel.BaseEntity;
import com.parkingsystem.modules.ocrresult.entity.enumerate.OCREngine;
import com.parkingsystem.modules.ocrresult.entity.enumerate.OCRResultStatus;
import com.parkingsystem.modules.parkingsessionimage.entity.ParkingSessionImage;
import com.parkingsystem.modules.staff.entity.Staff;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "ocr_results")
@Getter
@Setter
@NoArgsConstructor
public class OcrResult extends BaseEntity {
    @Column(name = "detected_plate", nullable = false,length = 20)
    @NotBlank(message = "Plate can not be null")
    private String detectedPlate;

    @NotNull(message = "confidence can not be null")
    @Column(precision = 5, scale = 4)
    @DecimalMin(value = "0.0")
    @DecimalMax(value = "1.0")
    private BigDecimal confidence;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "OCR status can not be null")
    private OCRResultStatus status;

    @Column(name = "reviewed_at")
    private Instant reviewedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "OCR engine can not be null")
    private OCREngine engine;

    @ManyToOne (fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "parking_session_image_id", nullable = false)
    private ParkingSessionImage parkingSessionImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_by")
    private Staff reviewedBy;
}
