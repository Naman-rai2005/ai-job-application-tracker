package com.namanrai.jobtracker.service;

import com.namanrai.jobtracker.ai.GeminiClient;
import com.namanrai.jobtracker.dto.AiAnalysisResponse;
import org.springframework.stereotype.Service;
@Service
public class AiAnalysisService {
    private final ApplicationService apps;
    private final GeminiClient gemini;
    public AiAnalysisService(ApplicationService apps, GeminiClient gemini) {
        this.apps = apps;
        this.gemini = gemini;
    }
    public AiAnalysisResponse analyze(Long id) {
        var a = apps.find(id);
        var result = gemini.analyze(a.getJobDescription());
        apps.saveAiResult(id, result);
        return result;
    }
}
