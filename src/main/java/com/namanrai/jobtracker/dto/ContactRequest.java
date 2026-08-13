package com.namanrai.jobtracker.dto;

import jakarta.validation.constraints.*;

public record ContactRequest(
@NotBlank String name, String role, String email, String linkedinUrl,
@NotNull Long companyId) {
}
