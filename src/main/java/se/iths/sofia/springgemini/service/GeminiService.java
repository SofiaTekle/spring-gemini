package se.iths.sofia.springgemini.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import se.iths.sofia.springgemini.entity.QuestionAnswer;
import se.iths.sofia.springgemini.repository.QuestionAnswerRepository;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GeminiService {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final QuestionAnswerRepository repository;

    private final WebClient webClient = WebClient.create(
            "https://generativelanguage.googleapis.com/v1beta"
    );

    private final String apiKey = System.getenv("GOOGLE_API_KEY");

    public String askGemini(String prompt) {

        if (apiKey == null || apiKey.isBlank()) {
            return "Ingen API-nyckel hittades.";
        }

        Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                        Map.of("parts", List.of(
                                Map.of("text", prompt)
                        ))
                )
        );

        try {
            String jsonResponse = webClient.post()
                    .uri("/models/gemini-3-flash-preview:generateContent")
                    .header("x-goog-api-key", apiKey)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            JsonNode root = objectMapper.readTree(jsonResponse);

            String answer = root.path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();

            QuestionAnswer questionAnswer = new QuestionAnswer();
            questionAnswer.setQuestion(prompt);
            questionAnswer.setAnswer(answer);
            questionAnswer.setCreatedAt(LocalDateTime.now());

            repository.save(questionAnswer);

            return answer;

        } catch (Exception e) {
            return "Fel vid anrop till Gemini: " + e.getMessage();
        }

    }


}
