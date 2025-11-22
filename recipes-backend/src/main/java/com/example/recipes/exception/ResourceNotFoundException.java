package com.example.recipes.exception;

/**
 * Exception to handle cases where a recipe is not found.
 */

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
