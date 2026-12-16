package com.parkingsystem.modules.feedbackattackment.entity;

import com.parkingsystem.modules.basemodel.BaseEntity;
import com.parkingsystem.modules.feedback.entity.Feedback;
import com.parkingsystem.modules.storedfile.entity.StoreFile;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "feedback_attachments")
@Getter
@Setter
@NoArgsConstructor
public class FeedbackAttachment extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "feedback_id", nullable = false)
    private Feedback feedback;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "stored_file_id", nullable = false)
    private StoreFile storedFile;
}
