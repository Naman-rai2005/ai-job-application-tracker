package com.namanrai.jobtracker.dto;

import java.time.LocalDateTime;

public record InterviewRoundResponse(Long id, String roundName,
     LocalDateTime scheduledAt, String outcome, String notes,
     Long applicationId) {
}
