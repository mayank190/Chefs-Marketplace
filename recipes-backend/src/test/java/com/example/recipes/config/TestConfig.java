package com.example.recipes.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

/*
 * This configuration is specifically loaded only during test execution.
 */

@TestConfiguration
public class TestConfig {

    // This prevents WebFlux or Swagger from auto-loading
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
