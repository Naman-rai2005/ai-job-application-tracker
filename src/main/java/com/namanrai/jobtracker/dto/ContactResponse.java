package com.namanrai.jobtracker.dto;

public record ContactResponse(Long id, String name, String role,
     String email, String linkedinUrl, Long companyId, String companyName) {
}
