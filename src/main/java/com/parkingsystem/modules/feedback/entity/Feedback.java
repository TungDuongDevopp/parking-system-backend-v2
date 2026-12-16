package com.parkingsystem.modules.feedback.entity;

import com.parkingsystem.modules.basemodel.AuditableEntity;
import com.parkingsystem.modules.customer.entity.Customer;
import com.parkingsystem.modules.feedback.entity.enumerate.FeedbackPriority;
import com.parkingsystem.modules.feedback.entity.enumerate.FeedbackStatus;
import com.parkingsystem.modules.feedback.entity.enumerate.FeedbackType;
import com.parkingsystem.modules.feedbackattackment.entity.FeedbackAttachment;
import com.parkingsystem.modules.staff.entity.Staff;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "feedbacks")
@Getter
@Setter
@NoArgsConstructor
public class Feedback  extends AuditableEntity {

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Feedback Type can not be null")
    @Column(nullable = false,name = "type")
    private FeedbackType type;

    @Column(length = 255,nullable = false)
    @NotBlank(message = "Subject can not be null")
    private String subject;

    @Column(nullable = false, columnDefinition = "NVARCHAR(MAX)")
    @NotBlank(message = "Content can not be null")
    private String content;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Priority can not be null")
    @Column(nullable = false)
    private FeedbackPriority priority;

    @Min(1)
    @Max(5)
    private Integer rating;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Status can not be null")
    @Column(nullable = false)
    private FeedbackStatus status;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String response;

    @Column(name = "processed_at")
    private Instant processedAt;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "posted_by",nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "resolved_by")
    private Staff staff;

    @OneToMany(mappedBy = "feedback")
    private List<FeedbackAttachment> attachments = new ArrayList<>();
}
