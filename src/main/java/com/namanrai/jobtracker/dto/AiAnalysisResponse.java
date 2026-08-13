package com.namanrai.jobtracker.dto;

import java.util.List;

public record AiAnalysisResponse(Integer matchScore, List<String > matchingSkills, List<String > missingSkills) {
}
