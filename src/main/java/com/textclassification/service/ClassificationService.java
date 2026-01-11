package com.textclassification.service;

import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Service;

import com.textclassification.model.Category;
import com.textclassification.model.ClassificationResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClassificationService {
    
    private final AiService aiService;
    
    public ClassificationResponse classifyText(String text) {
        try {
            log.info("Classifying text: {}", text);
            
            // Call AI service asynchronously
            CompletableFuture<Category> categoryFuture = aiService.classifyText(text);
            
            // Wait for the result (in production, you might want to handle this differently)
            Category category = categoryFuture.get();
            
            // Calculate confidence
            Double confidence = aiService.calculateConfidence(category, text);
            
            log.info("Classification result: Category={}, Confidence={}", category.getValue(), confidence);
            
            return new ClassificationResponse(
                    category.getValue(),
                    confidence,
                    text
            );
        } catch (Exception e) {
            log.error("Error during classification: {}", e.getMessage(), e);
            // Fallback to rule-based classification
            Category fallbackCategory = Category.fromString(text);
            Double fallbackConfidence = aiService.calculateConfidence(fallbackCategory, text);
            
            return new ClassificationResponse(
                    fallbackCategory.getValue(),
                    fallbackConfidence,
                    text
            );
        }
    }
}

