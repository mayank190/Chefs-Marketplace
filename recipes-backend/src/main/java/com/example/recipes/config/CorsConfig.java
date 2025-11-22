package com.example.recipes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This configuration enables your frontend (React app running on a different
 * port)
 * to communicate with the backend (Spring Boot API)
 */

@Configuration
public class CorsConfig {

    // Logger to track configuration activity
    private static final Logger logger = LoggerFactory.getLogger(CorsConfig.class);

    @Bean
    public WebMvcConfigurer corsConfigurer() {

        logger.info("Initializing CORS configuration.");

        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {

                logger.info("Applying CORS rules: Allowing all origins, headers and methods.");

                registry.addMapping("/**") // Apply these settings to all endpoints
                        .allowedOriginPatterns("*") // Connects to the frontend
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*")
                        .allowCredentials(true);

                logger.info("CORS configuration successfully applied.");
            }
        };
    }
}
