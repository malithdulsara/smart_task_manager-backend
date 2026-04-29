package lk.icet.smart_task_manager.service.impl;

import lk.icet.smart_task_manager.service.AiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;

@Service
public class AiServiceImpl implements AiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.url}")
    private String apiUrl;

    @Override
    public String getSubTaskSuggestions(String taskTitle) {
        RestTemplate restTemplate = new RestTemplate();

        // 100% Safe URL Builder
        // fromHttpUrl වෙනුවට fromUriString දාන්න
        String finalUrl = UriComponentsBuilder.fromUriString(apiUrl)
                .queryParam("key", apiKey)
                .toUriString();

        String prompt = "Give me 3 short actionable sub-tasks for: " + taskTitle + ". Return only bullet points.";

        Map<String, Object> requestBody = Map.of(
                "contents", List.of(Map.of(
                        "parts", List.of(Map.of("text", prompt))
                ))
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        try {
            // දැන් මෙතන finalUrl එකම පේන්න හැදුවා
            System.out.println("🚀 AI Request Sent to: " + finalUrl);

            ResponseEntity<Map> response = restTemplate.postForEntity(finalUrl, entity, Map.class);

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                List candidates = (List) response.getBody().get("candidates");
                if (candidates != null && !candidates.isEmpty()) {
                    Map firstCandidate = (Map) candidates.get(0);
                    Map content = (Map) firstCandidate.get("content");
                    List parts = (List) content.get("parts");
                    Map firstPart = (Map) parts.get(0);
                    return firstPart.get("text").toString();
                }
            }
            return "AI returned an empty response.";

        } catch (HttpStatusCodeException e) {
            // මේක තමයි වැදගත්ම තැන! Google එකෙන් එන original error එක මෙතන print වෙනවා.
            System.err.println("❌ Google API Error: " + e.getResponseBodyAsString());
            return "AI Error (See Console): " + e.getStatusCode();
        } catch (Exception e) {
            System.err.println("❌ Internal System Error: " + e.getMessage());
            return "Internal Error: Check Backend Console.";
        }
    }
}