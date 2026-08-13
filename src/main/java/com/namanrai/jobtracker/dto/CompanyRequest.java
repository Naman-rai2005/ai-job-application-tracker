package com.namanrai.jobtracker.dto;

import jakarta.validation.constraints.*;

public record CompanyRequest(
@NotBlank String name, String website, String industry, String location) {
}
