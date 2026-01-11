package com.textclassification.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Data
@Configuration
@ConfigurationProperties(prefix = "ai.api")
public class ApiConfig {
    private String key;
    private String url;
    private String model;
}

