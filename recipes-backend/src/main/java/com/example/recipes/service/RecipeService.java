package com.example.recipes.service;

import com.example.recipes.model.Recipe;
import com.example.recipes.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.stream.Collectors;

/*
 * Communicates between the controller and repository layers.
 * Fetches, processes, and manages recipe data, including external API integration.
 */

@Service
public class RecipeService {

    private static final Logger log = LoggerFactory.getLogger(RecipeService.class); // Logger added

    @Autowired
    private RecipeRepository recipeRepository; // Injects RecipeRepository for DB operations

    @Autowired
    private WebClient.Builder webClientBuilder; // WebClient used for calling external APIs

    // Get all recipes

    @Cacheable(value = "allRecipesCache")   // Cache the result of fetching all recipes
    public List<Recipe> getAll() {
        log.info("Fetching all recipes from database"); // Logging
        return recipeRepository.findAll();
    }

    // Get recipe by ID

    @Cacheable(value = "recipeCache", key = "#id")    // Cache each recipe by ID
    public Recipe getById(Long id) {

        log.info("Fetching recipe by ID: {}", id); // Logging

        return recipeRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Recipe not found with ID: {}", id); // Logging
                    return new RuntimeException("Recipe not found with ID: " + id);
                });
    }

    // Free text search (name or cuisine)

    @Cacheable(value = "searchCache", key = "#text")    // Cache search results per search-text
    public List<Recipe> search(String text) {
        
        log.info("Searching recipes with text: {}", text); // Logging

        if (text == null || text.isEmpty()) {
            log.warn("Search text is empty so returning empty list."); // Logging
            return Collections.emptyList();
        }
        return recipeRepository.findByNameContainingIgnoreCaseOrCuisineContainingIgnoreCase(text, text);
    }

    // Load data from DummyJSON into H2 DB

    @CacheEvict(value = {"allRecipesCache", "recipeCache", "searchCache"}, allEntries = true)   // Clear all caches when loading new data so data stays fresh
    public String loadRecipesFromExternal() {

        log.info("Calling external API to load recipes."); // Logging

        try {
            // Fetch JSON data from DummyJSON external API
            Map<String, Object> response = webClientBuilder.build()
                    .get()
                    .uri("https://dummyjson.com/recipes")
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            //Validate response
            if (response == null || !response.containsKey("recipes")) {
                log.error("External API returned invalid data."); // Logging
                return "Failed to fetch recipes from external API";
            }

            // Extract and map data into Recipe objects
            List<Map<String, Object>> recipes = (List<Map<String, Object>>) response.get("recipes");
            List<Recipe> recipeEntities = recipes.stream()
                    .map(this::mapToRecipe)
                    .collect(Collectors.toList());

            // Replace old data with new recipes in database
            log.info("Saving {} recipes to database (replacing old data)", recipeEntities.size()); // Logging

            recipeRepository.deleteAll();
            recipeRepository.saveAll(recipeEntities);

            log.info("Successfully loaded recipes from external API."); // Logging

            return "Loaded " + recipeEntities.size() + " recipes successfully.";
        } catch (Exception e) {
            log.error("Error loading recipes from external API: {}", e.getMessage()); // Logging
            return "Error loading recipes: " + e.getMessage();
        }
    }

    // Convert JSON (Map) data into a Recipe entity object
    @SuppressWarnings("unchecked")
    private Recipe mapToRecipe(Map<String, Object> data) {
        log.debug("Mapping external API data to Recipe entity: {}", data); // Logging
        Recipe recipe = new Recipe();

        // Map basic fields
        recipe.setId(Long.valueOf(data.get("id").toString()));
        recipe.setName((String) data.get("name"));
        recipe.setCuisine((String) data.get("cuisine"));
        recipe.setDifficulty((String) data.getOrDefault("difficulty", "Unknown"));
        recipe.setPrepTimeMinutes(toInt(data.get("prepTimeMinutes")));
        recipe.setCookTimeMinutes(toInt(data.get("cookTimeMinutes")));
        recipe.setServings(toInt(data.get("servings")));
        recipe.setCaloriesPerServing(toInt(data.get("caloriesPerServing")));
        recipe.setImage((String) data.getOrDefault("image", ""));
        recipe.setTags((List<String>) data.getOrDefault("tags", new ArrayList<>()));

        // Add additional fields
        recipe.setRating(toDouble(data.get("rating")));
        recipe.setReviewCount(toInt(data.get("reviewCount")));
        recipe.setUserId(toInt(data.get("userId")));
        recipe.setIngredients((List<String>) data.getOrDefault("ingredients", new ArrayList<>()));
        recipe.setInstructions((List<String>) data.getOrDefault("instructions", new ArrayList<>()));
        recipe.setMealType((List<String>) data.getOrDefault("mealType", new ArrayList<>()));

        return recipe;
    }

    // Convert an object to an integer
    private int toInt(Object obj) {
        if (obj == null) return 0;
        try {
            return Integer.parseInt(obj.toString());
        } catch (NumberFormatException e) {
            log.warn("Failed to convert to int: {}", obj);  // Logging
            return 0;
        }
    }

    // Convert an object to a double
    private double toDouble(Object obj) {
        if (obj == null) return 0.0;
        try {
            return Double.parseDouble(obj.toString());
        } catch (NumberFormatException e) {
            log.warn("Failed to convert to double: {}", obj); // Logging
            return 0.0;
        }
    }
}
