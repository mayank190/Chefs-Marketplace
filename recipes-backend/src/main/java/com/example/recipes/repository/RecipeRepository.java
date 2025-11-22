package com.example.recipes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.recipes.model.Recipe;
import org.springframework.stereotype.Repository;
import java.util.List;

/*
 * Method to search recipes by name or cuisine.
 */

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findByNameContainingIgnoreCaseOrCuisineContainingIgnoreCase(String name, String cuisine);
}
