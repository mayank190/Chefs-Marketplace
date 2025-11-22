package com.example.recipes.model;

import jakarta.persistence.*;
import java.util.List;

/*
 * Maps to the 'recipes' table and holds all recipe attributes fetched from DummyJSON API.
 */

@Entity
@Table(name = "recipes")
public class Recipe {

    // Unique identifier for each recipe (Primary Key)
    @Id
    private Long id;

    // Name of the recipe
    private String name;

    // Cuisine type
    private String cuisine;

    // Difficulty level
    private String difficulty;

    // Time required for preparation
    private int prepTimeMinutes;

    // Time required for cooking
    private int cookTimeMinutes;

    // Number of servings the recipe yields
    private int servings;

    // Calories per serving
    private int caloriesPerServing;

    // Image URL representing the dish
    private String image;

    // Average rating given to the recipe
    private double rating;

    // Total number of reviews submitted
    private int reviewCount;

    // ID of the user who uploaded the recipe
    private Integer userId;

    // List of tags describing recipe type or category
    @ElementCollection
    private List<String> tags;

    // List of ingredients required for the recipe
    @ElementCollection
    private List<String> ingredients;

    // Step-by-step cooking instructions
    @ElementCollection
    private List<String> instructions;

    // Meal type
    @ElementCollection
    private List<String> mealType;

    // Default no-argument constructor required by JPA
    public Recipe() {}

    // Getters and Setters for all fields — used for data access
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public int getPrepTimeMinutes() { return prepTimeMinutes; }
    public void setPrepTimeMinutes(int prepTimeMinutes) { this.prepTimeMinutes = prepTimeMinutes; }

    public int getCookTimeMinutes() { return cookTimeMinutes; }
    public void setCookTimeMinutes(int cookTimeMinutes) { this.cookTimeMinutes = cookTimeMinutes; }

    public int getServings() { return servings; }
    public void setServings(int servings) { this.servings = servings; }

    public int getCaloriesPerServing() { return caloriesPerServing; }
    public void setCaloriesPerServing(int caloriesPerServing) { this.caloriesPerServing = caloriesPerServing; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getReviewCount() { return reviewCount; }
    public void setReviewCount(int reviewCount) { this.reviewCount = reviewCount; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }

    public List<String> getInstructions() { return instructions; }
    public void setInstructions(List<String> instructions) { this.instructions = instructions; }

    public List<String> getMealType() { return mealType; }
    public void setMealType(List<String> mealType) { this.mealType = mealType; }
}
