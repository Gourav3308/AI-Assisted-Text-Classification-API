package com.textclassification.service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.textclassification.config.ApiConfig;
import com.textclassification.model.Category;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Service
@Slf4j
public class AiService {
    
    private final ApiConfig apiConfig;
    private final WebClient webClient;
    
    public AiService(ApiConfig apiConfig) {
        this.apiConfig = apiConfig;
        this.webClient = WebClient.builder()
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + apiConfig.getKey())
                .build();
    }
    
    public CompletableFuture<Category> classifyText(String text) {
        String prompt = buildClassificationPrompt(text);
        
        return callAiApi(prompt)
                .map(this::parseAiResponse)
                .onErrorResume(ex -> {
                    log.error("Error calling AI API: {}", ex.getMessage());
                    // Fallback to rule-based classification if AI fails
                    return Mono.just(Category.fromString(text));
                })
                .toFuture();
    }
    
    private String buildClassificationPrompt(String text) {
        return "Classify the following text into one of these categories: Complaint, Query, Feedback, or Other. " +
               "Respond with ONLY the category name. Text: " + text;
    }
    
    private Mono<String> callAiApi(String prompt) {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", apiConfig.getModel());
        
        Map<String, Object> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", prompt);
        
        requestBody.put("messages", java.util.List.of(message));
        requestBody.put("max_tokens", 50);
        requestBody.put("temperature", 0.3);
        
        return webClient.post()
                .uri(apiConfig.getUrl())
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> {
                    @SuppressWarnings("unchecked")
                    java.util.List<Map<String, Object>> choicesList = (java.util.List<Map<String, Object>>) response.get("choices");
                    Map<String, Object> firstChoice = choicesList.get(0);
                    @SuppressWarnings("unchecked")
                    Map<String, Object> messageMap = (Map<String, Object>) firstChoice.get("message");
                    return (String) messageMap.get("content");
                })
                .onErrorMap(WebClientResponseException.class, ex -> {
                    log.error("AI API error: Status={}, Body={}", ex.getStatusCode(), ex.getResponseBodyAsString());
                    throw new RuntimeException("Failed to call AI API: " + ex.getMessage(), ex);
                });
    }
    
    private Category parseAiResponse(String aiResponse) {
        if (aiResponse == null || aiResponse.trim().isEmpty()) {
            return Category.OTHER;
        }
        
        return Category.fromString(aiResponse.trim());
    }
    
    public Double calculateConfidence(Category category, String originalText) {
        // Simple confidence calculation based on keyword matching
        // In a real scenario, this would come from the AI model
        String lowerText = originalText.toLowerCase();
        
        int matches = 0;
        int totalKeywords = 0;
        
        switch (category) {
            case COMPLAINT:
                String[] complaintKeywords = {"complaint", "problem", "issue", "error", "wrong", "bad", "terrible", "horrible"};
                totalKeywords = complaintKeywords.length;
                for (String keyword : complaintKeywords) {
                    if (lowerText.contains(keyword)) matches++;
                }
                break;
            case QUERY:
                String[] queryKeywords = {"query", "question", "ask", "how", "what", "when", "where", "why", "who"};
                totalKeywords = queryKeywords.length;
                for (String keyword : queryKeywords) {
                    if (lowerText.contains(keyword)) matches++;
                }
                break;
            case FEEDBACK:
                String[] feedbackKeywords = {"feedback", "review", "suggestion", "comment", "opinion", "rating", "recommend"};
                totalKeywords = feedbackKeywords.length;
                for (String keyword : feedbackKeywords) {
                    if (lowerText.contains(keyword)) matches++;
                }
                break;
            default:
                return 0.5; // Default confidence for "Other"
        }
        
        // Calculate confidence based on keyword matches
        double baseConfidence = (double) matches / Math.max(totalKeywords, 1);
        
        // Normalize to 0.5-1.0 range (at least 50% confidence if classified)
        return 0.5 + (baseConfidence * 0.5);
    }
}

