package com.example.recipes;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.cache.annotation.EnableCaching;

/*
 * This class bootstraps the Spring Boot application, initializes the Spring context, and starts the embedded Tomcat server.
 * - Launch the Spring Boot application.
 * - Register global beans like WebClient for HTTP communication.
 */

@EnableCaching
@SpringBootApplication
public class RecipesBackendApplication {

    // Starting point of the Spring Boot backend application.
    public static void main(String[] args) {
        SpringApplication.run(RecipesBackendApplication.class, args);
    }

    // Used in RecipeService to fetch data from https://dummyjson.com/recipes.
    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
