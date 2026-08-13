package com.namanrai.jobtracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.*;
@Entity
@Table(name = "applications", indexes = {
@Index(name = "idx_app_status", columnList = "status"),
@Index(name = "idx_app_company", columnList = "company_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Application {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank
    @Column(nullable = false) private String role;
    @Lob
    @Column(columnDefinition = "TEXT") private String jobDescription;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false) private ApplicationStatus status = ApplicationStatus.SAVED;
    private LocalDate appliedDate;
    private String source;
    private Integer matchScore;
    @Lob
    @Column(columnDefinition = "TEXT") private String matchingSkills;
    @Lob
    @Column(columnDefinition = "TEXT") private String missingSkills;
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "company_id", nullable = false) private Company company;
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "contact_id") private Contact contact;
@OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude private List<InterviewRound > interviewRounds = new ArrayList<> ();
}
