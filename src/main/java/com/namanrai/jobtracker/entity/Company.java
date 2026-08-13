package com.namanrai.jobtracker.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.util.*;
@Entity
@Table(name = "companies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Company {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank
    @Column(nullable = false) private String name;
    private String website;
    private String industry;
    private String location;
@OneToMany(mappedBy = "company")
    @ToString.Exclude
    @JsonIgnore private List<Application > applications = new ArrayList<> ();
@OneToMany(mappedBy = "company")
    @ToString.Exclude
    @JsonIgnore private List<Contact > contacts = new ArrayList<> ();
}
