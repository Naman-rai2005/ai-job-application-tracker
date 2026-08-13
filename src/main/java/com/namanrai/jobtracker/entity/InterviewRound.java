package com.namanrai.jobtracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "interview_rounds")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InterviewRound {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank
    @Column(nullable = false) private String roundName;
    private LocalDateTime scheduledAt;
    private String outcome;
    private String notes;
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "application_id", nullable = false) private Application application;
}
