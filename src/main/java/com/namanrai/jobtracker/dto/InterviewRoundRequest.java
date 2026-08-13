package com.namanrai.jobtracker.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record InterviewRoundRequest(
@NotBlank String roundName, LocalDateTime scheduledAt, String outcome, String notes,
@NotNull Long applicationId) {
}
