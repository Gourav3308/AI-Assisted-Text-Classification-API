package com.textclassification.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.textclassification.model.ClassificationRequest;
import com.textclassification.model.ClassificationResponse;
import com.textclassification.service.ClassificationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Slf4j
public class ClassificationController {
    
    private final ClassificationService classificationService;
    
    @PostMapping("/classify")
    public ResponseEntity<ClassificationResponse> classifyText(
            @Valid @RequestBody ClassificationRequest request) {
        
        log.info("Received classification request for text: {}", request.getText());
        
        try {
            ClassificationResponse response = classificationService.classifyText(request.getText());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error processing classification request: {}", e.getMessage(), e);
            throw e; // Will be handled by exception handler
        }
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Service is running");
    }
}

