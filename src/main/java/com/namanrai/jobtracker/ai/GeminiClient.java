package com.namanrai.jobtracker.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.namanrai.jobtracker.dto.AiAnalysisResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Component
public class GeminiClient {

    private final WebClient client;
    private final ObjectMapper mapper;
    private final String apiKey;
    private final String model;
    private final String profile;

    public GeminiClient(
            WebClient.Builder builder,
            ObjectMapper mapper,
            @Value("${gemini.api-key:}") String apiKey,
            @Value("${gemini.model:gemini-3.1-flash-lite}") String model,
            @Value("${candidate.profile:}") String profile) {
        this.client = builder.baseUrl("https://generativelanguage.googleapis.com").build();
        this.mapper = mapper;
        this.apiKey = apiKey;
        this.model = model;
        this.profile = profile;
    }

    public AiAnalysisResponse analyze(String jobDescription) {
        if (apiKey.isBlank()) {
            throw new IllegalStateException("Gemini API key is not configured. Set GEMINI_API_KEY.");
        }
        if (jobDescription == null || jobDescription.isBlank()) {
            throw new IllegalArgumentException("Job description is required for AI analysis.");
        }

        String prompt = """
                You are a job application assistant.
                Compare the candidate profile with the job description.
                Return ONLY valid JSON with exactly these fields:
                matchScore (integer 0-100), matchingSkills (array of strings), missingSkills (array of strings).
                Do not add markdown or explanatory text.
                Candidate profile:
                %s
                Job description:
                %s
                """.formatted(profile, jobDescription);

        Map<String, Object> body = Map.of(
                "contents", List.of(Map.of("parts", List.of(Map.of("text", prompt)))),
                "generationConfig", Map.of(
                        "responseMimeType", "application/json",
                        "temperature", 0.1));

        try {
            String raw = client.post()
                    .uri(uri -> uri.path("/v1beta/models/{model}:generateContent").build(model))
                    .header("x-goog-api-key", apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .onStatus(
                            status -> status.isError(),
                            response -> response.bodyToMono(String.class)
                                    .flatMap(error -> Mono.error(new IllegalStateException(
                                            "Gemini API request failed: " + error))))
                    .bodyToMono(String.class)
                    .block();

            JsonNode root = mapper.readTree(raw);
            JsonNode candidates = root.path("candidates");
            if (!candidates.isArray() || candidates.isEmpty()) {
                throw new IllegalStateException("Gemini returned no analysis candidate.");
            }

            String text = candidates.get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText(null);
            if (text == null || text.isBlank()) {
                throw new IllegalStateException("Gemini returned an empty analysis.");
            }

            AiAnalysisResponse result = mapper.readValue(text, AiAnalysisResponse.class);
            validate(result);
            return result;
        } catch (IllegalStateException | IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException("Gemini returned an unreadable AI analysis response.", e);
        }
    }

    private void validate(AiAnalysisResponse result) {
        if (result.matchScore() == null || result.matchScore() < 0 || result.matchScore() > 100) {
            throw new IllegalStateException("Gemini returned an invalid match score.");
        }
        if (result.matchingSkills() == null || result.missingSkills() == null) {
            throw new IllegalStateException("Gemini returned an incomplete skill analysis.");
        }
    }
}