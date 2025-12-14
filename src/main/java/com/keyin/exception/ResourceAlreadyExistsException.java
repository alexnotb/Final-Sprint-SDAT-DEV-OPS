package com.keyin.exception;

/**
 * Custom exception thrown when a resource already exists (duplicate).
 */
public class ResourceAlreadyExistsException extends RuntimeException {

    public ResourceAlreadyExistsException(String message) {
        super(message);
    }

    public ResourceAlreadyExistsException(String resourceName, String field, String value) {
        super("%s already exists with %s: %s".formatted(resourceName, field, value));
    }
}
