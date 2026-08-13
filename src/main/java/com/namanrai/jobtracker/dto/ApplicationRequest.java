package com.namanrai.jobtracker.dto;

import com.namanrai.jobtracker.entity.ApplicationStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record ApplicationRequest(
@NotBlank String role,
@NotBlank String jobDescription,
@NotNull ApplicationStatus status, LocalDate appliedDate, String source,
@NotNull Long companyId, Long contactId) {
}
