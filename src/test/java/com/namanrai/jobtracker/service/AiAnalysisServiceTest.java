package com.namanrai.jobtracker.service;

import com.namanrai.jobtracker.ai.GeminiClient;
import com.namanrai.jobtracker.dto.AiAnalysisResponse;
import com.namanrai.jobtracker.entity.Application;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito. * ;

class AiAnalysisServiceTest {
    @Mock ApplicationService applications;
    @Mock GeminiClient gemini;
    AiAnalysisServiceTest() {
        MockitoAnnotations.openMocks(this);
    }
    @Test void analyzeCallsGeminiAndPersistsResult() {
        Application app = new Application();
        app.setId(7L);
        app.setJobDescription("Java Spring Boot backend role");
        when(applications.find(7L)).thenReturn(app);
        AiAnalysisResponse result = new AiAnalysisResponse(88, List.of("Java", "Spring Boot"), List.of("AWS"));
        when(gemini.analyze(app.getJobDescription())).thenReturn(result);
        AiAnalysisResponse actual = new AiAnalysisService(applications, gemini).analyze(7L);
        assertEquals(88, actual.matchScore());
        verify(gemini).analyze(app.getJobDescription());
        verify(applications).saveAiResult(7L, result);
    }
}
