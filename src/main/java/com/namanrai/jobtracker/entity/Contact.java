package com.namanrai.jobtracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
@Entity
@Table(name = "contacts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contact {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank
    @Column(nullable = false) private String name;
    private String role;
    private String email;
    private String linkedinUrl;
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "company_id", nullable = false) private Company company;
}
