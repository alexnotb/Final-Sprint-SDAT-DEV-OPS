package com.keyin.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Home controller providing welcome message and API endpoints information.
 */
@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("application", "Airport Management System");
        response.put("version", "1.0.0");
        response.put("javaVersion", System.getProperty("java.version"));
        response.put("status", "running");
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("airports", "/api/airports");
        endpoints.put("airlines", "/api/airlines");
        endpoints.put("aircraft", "/api/aircraft");
        endpoints.put("flights", "/api/flights");
        endpoints.put("gates", "/api/gates");
        endpoints.put("h2Console", "/h2-console");
        
        response.put("endpoints", endpoints);
        
        return response;
    }
}
