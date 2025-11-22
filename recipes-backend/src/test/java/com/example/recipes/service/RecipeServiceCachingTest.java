package com.example.recipes.service;

import com.example.recipes.model.Recipe;
import com.example.recipes.repository.RecipeRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.cache.CacheManager;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;

import static org.mockito.Mockito.*;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD) // Ensures fresh cache before each test
class RecipeServiceCachingTest {

    @Autowired
    private RecipeService recipeService;

    @MockBean
    private RecipeRepository recipeRepository;

    @Autowired
    private CacheManager cacheManager;

    @Test
    void testGetAllCaching() {
        Recipe recipe = new Recipe();
        recipe.setId(1L);
        recipe.setName("Pasta");

        when(recipeRepository.findAll()).thenReturn(List.of(recipe));

        // First call should hit DB
        List<Recipe> firstCall = recipeService.getAll();

        // Second call should return from cache (no DB query)
        List<Recipe> secondCall = recipeService.getAll();

        // Verify repository was called only once
        verify(recipeRepository, times(1)).findAll();

        System.out.println(firstCall);
        System.out.println(secondCall);
    }

    @Test
    void testCacheClearedWhenLoadingNewData() {

        // Call data loading method which clears cache
        recipeService.loadRecipesFromExternal();

        // After cache is cleared DB should be called again
        recipeService.getAll();
        recipeService.getAll();

        // Verify repository was called only once
        verify(recipeRepository, times(1)).findAll();
    }
}
