package com.namanrai.jobtracker.dto;

import com.namanrai.jobtracker.entity.ApplicationStatus;

import java.time.LocalDate;

public record ApplicationResponse(
        Long id,
        String role,
        String jobDescription,
        ApplicationStatus status,
        LocalDate appliedDate,
        String source,
        Integer matchScore,
        String matchingSkills,
        String missingSkills,
        Long companyId,
        String companyName,
        Long contactId) {
}
