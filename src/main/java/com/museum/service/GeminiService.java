package com.museum.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GeminiService {

    @Value("${gemini.api.key:}") // Default to empty if missing
    private String apiKey;

    private static final String GEMINI_API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-flash-latest:generateContent?key=";

    public String getAnswer(String context, String question) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            return "The Gemini API key is missing. Please add gemini.api.key=YOUR_API_KEY in your application.properties file to enable the smart chat assistant.";
        }

        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = GEMINI_API_URL + apiKey;

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String prompt = "You are an expert, knowledgeable, and polite museum guide acting on behalf of the HistoraX Exhibition. "
                    +
                    "You will be provided with factual context from our museum's database about the artifact the user is currently looking at. "
                    +
                    "Use this context to inform your answer. " +
                    "If the user asks a broader historical question, or asks about related artifacts or concepts that are not strictly in the context, you MAY use your vast general world knowledge to answer them beautifully. "
                    +
                    "Keep your answer engaging, informative, and conversational like a real human guide, u can include bullet points as well, make sure to answer in a way that is easy to understand for a general audience and in not more than 20 words when the question that can be answered in short such as material, place, year, etc, other than that u can answer the question in a detailed way and in about 100-150 words. \n\n"
                    +
                    "Context (Current Artifact Database Facts): \n" + context + "\n\n" +
                    "Visitor Question: " + question;

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("contents", Collections.singletonList(
                    Collections.singletonMap("parts", Collections.singletonList(
                            Collections.singletonMap("text", prompt)))));

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
            ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);

            if (response.getBody() != null && response.getBody().containsKey("candidates")) {
                List<Map<String, Object>> candidates = (List<Map<String, Object>>) response.getBody().get("candidates");
                if (!candidates.isEmpty()) {
                    Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
                    List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");
                    return (String) parts.get(0).get("text");
                }
            }
            return "I'm sorry, I encountered an issue while reviewing the archives.";
        } catch (Exception e) {
            e.printStackTrace();
            return "An internal server error occurred while contacting Gemini AI: " + e.getMessage();
        }
    }
}
