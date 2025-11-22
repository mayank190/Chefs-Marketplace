package com.example.recipes.service;

import com.example.recipes.model.Recipe;
import com.example.recipes.repository.RecipeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


/*
 * Unit test class
 * Tests the logic without touching DB or external APIs.
 */

class RecipeServiceTest {

    @Mock
    private RecipeRepository recipeRepository;

    @InjectMocks
    private RecipeService recipeService;

    private Recipe recipe;

    /*
     * Initializes mocks and sets up a test recipe before each test runs.
     */

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        recipe = new Recipe();
        recipe.setId(1L);
        recipe.setName("Pasta");
        recipe.setCuisine("Italian");
        recipe.setPrepTimeMinutes(15);
    }

    /*
     * Test Case: Verify that getAll() returns all recipes from the repository.
     */

    @Test
    void testGetAll() {
        when(recipeRepository.findAll()).thenReturn(Arrays.asList(recipe));
        List<Recipe> result = recipeService.getAll();
        assertEquals(1, result.size());
        assertEquals("Pasta", result.get(0).getName());
    }

    /*
     * Test Case: Verify that getById() returns a recipe when the ID exists.
     */

    @Test
    void testGetById() {
        when(recipeRepository.findById(1L)).thenReturn(Optional.of(recipe));
        Recipe result = recipeService.getById(1L);
        assertNotNull(result);
        assertEquals("Italian", result.getCuisine());
    }

    /*
     * Test Case: Verify that getById() throws an exception when recipe not found.
     */

    @Test
    void testGetByIdNotFound() {
        when(recipeRepository.findById(2L)).thenReturn(Optional.empty());
        Exception exception = assertThrows(RuntimeException.class, () -> recipeService.getById(2L));
        assertTrue(exception.getMessage().contains("Recipe not found"));
    }

    /*
     * Test Case: Verify that search() calls repository correctly and returns results.
     */

    @Test
    void testSearch() {
        when(recipeRepository.findByNameContainingIgnoreCaseOrCuisineContainingIgnoreCase("pasta", "pasta"))
                .thenReturn(Arrays.asList(recipe));
        List<Recipe> results = recipeService.search("pasta");
        assertEquals(1, results.size());
        verify(recipeRepository, times(1))
                .findByNameContainingIgnoreCaseOrCuisineContainingIgnoreCase("pasta", "pasta");
    }
}
