package com.keyin.exception;

/**
 * Custom exception thrown when a requested resource is not found.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resourceName, Long id) {
        super("%s not found with id: %d".formatted(resourceName, id));
    }

    public ResourceNotFoundException(String resourceName, String field, String value) {
        super("%s not found with %s: %s".formatted(resourceName, field, value));
    }
}
