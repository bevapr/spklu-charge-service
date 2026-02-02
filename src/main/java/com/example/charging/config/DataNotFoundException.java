package com.example.charging.config;

public class DataNotFoundException extends RuntimeException {
    public DataNotFoundException(String message) {
        super(message);
    }

    public DataNotFoundException(String resource, String id) {
        super(String.format("%s with id %s not found", resource, id));
    }
}