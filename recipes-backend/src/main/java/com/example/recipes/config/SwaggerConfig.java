package com.example.recipes.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class configures the OpenAPI (Swagger) for the backend.
 * Application runs on : http://localhost:8082/swagger-ui/index.html
 */

@Configuration
public class SwaggerConfig {

    // Logger to track Swagger configuration initialization
    private static final Logger logger = LoggerFactory.getLogger(SwaggerConfig.class);

    // This holds metadata about the API such as title, description and version.

    @Bean
    public OpenAPI recipeOpenAPI() {

        logger.info("Initializing Swagger/OpenAPI configuration.");

        return new OpenAPI()
                .info(new Info()
                        .title("Recipe API")
                        .description("API documentation for the Recipe Backend Application by Mayank Dhama")
                        .version("1.0.0"));

    }
}
