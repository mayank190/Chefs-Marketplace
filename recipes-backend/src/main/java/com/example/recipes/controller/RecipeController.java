package com.example.recipes.controller;

import com.example.recipes.model.Recipe;
import com.example.recipes.service.RecipeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Handles all incoming HTTP requests.
 * It defines endpoints for:
 * - Fetching all recipes
 * - Getting a recipe by ID
 * - Searching recipes by text
 * - Loading recipes from the external DummyJSON API into the H2 database
 */

/*
 * Annotated with Swagger/OpenAPI metadata so all endpoints appear clearly in
 * Swagger UI: http://localhost:8082/swagger-ui/index.html
 */

@RestController
@RequestMapping("/api/recipes") // Base path for all recipe-related endpoints
@Tag(name = "Recipe API", description = "Endpoints for managing and searching recipes")
public class RecipeController {

    private static final Logger log = LoggerFactory.getLogger(RecipeController.class); // Logger addede

    private final RecipeService recipeService;

    /*
     * * Using constructor injection is getting used as it makes the class more
     * testable and adheres to SOLID principles.
     */

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    /**
     * Fetching all recipes data from H2 database by ID, Name/Cuisine
     */

    @Operation(summary = "Get all recipes from H2 database")
    @GetMapping
    public List<Recipe> getAll() {
        log.info("Received request to get all recipes."); // Logging
        List<Recipe> recipes = recipeService.getAll();
        log.info("Returning {} recipes", recipes.size()); // Logging
        return recipeService.getAll();
    }

    @Operation(summary = "Get a specific recipe by its ID")
    @GetMapping("/{id:[0-9]+}")
    public Recipe getById(@PathVariable Long id) {
        log.info("Received request for search by id:", id); // Logging
        Recipe recipe = recipeService.getById(id);
        log.info("Found recipe: {}", recipe.getName()); // Logging
        return recipeService.getById(id);
    }

    @Operation(summary = "Search recipes by name or cuisine")
    @GetMapping("/search")
    public List<Recipe> search(@RequestParam String text) {
        log.info("Received request for search:", text); // Logging
        List<Recipe> results = recipeService.search(text);
        log.info("Search returned {} results", results.size()); // Logging
        return recipeService.search(text);
    }

    @Operation(summary = "Load recipes from DummyJSON into in-memory H2 database")
    @PostMapping("/load")
    public String loadRecipesFromExternal() {
        log.info("Received request now loading external API data"); // Logging
        String response = recipeService.loadRecipesFromExternal();
        log.info("Load operation result: {}", response); // Logging
        return recipeService.loadRecipesFromExternal();
    }
}
