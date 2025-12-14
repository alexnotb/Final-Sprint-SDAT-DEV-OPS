package com.keyin.controller;

import com.keyin.domain.Airline;
import com.keyin.service.AirlineService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Airline endpoints.
 * Provides CRUD operations and search functionality for airlines.
 */
@RestController
@RequestMapping("/api/airlines")
@CrossOrigin(origins = "*")
public class AirlineController {

    private final AirlineService airlineService;

    @Autowired
    public AirlineController(AirlineService airlineService) {
        this.airlineService = airlineService;
    }

    /**
     * Get all airlines.
     * GET /api/airlines
     */
    @GetMapping
    public ResponseEntity<List<Airline>> getAllAirlines() {
        return ResponseEntity.ok(airlineService.getAllAirlines());
    }

    /**
     * Get an airline by ID.
     * GET /api/airlines/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Airline> getAirlineById(@PathVariable Long id) {
        return ResponseEntity.ok(airlineService.getAirlineById(id));
    }

    /**
     * Get an airline by code.
     * GET /api/airlines/code/{code}
     */
    @GetMapping("/code/{code}")
    public ResponseEntity<Airline> getAirlineByCode(@PathVariable String code) {
        return ResponseEntity.ok(airlineService.getAirlineByCode(code));
    }

    /**
     * Get airlines by country.
     * GET /api/airlines/country/{country}
     */
    @GetMapping("/country/{country}")
    public ResponseEntity<List<Airline>> getAirlinesByCountry(@PathVariable String country) {
        return ResponseEntity.ok(airlineService.getAirlinesByCountry(country));
    }

    /**
     * Search airlines by name.
     * GET /api/airlines/search?name={name}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Airline>> searchAirlines(@RequestParam String name) {
        return ResponseEntity.ok(airlineService.searchAirlinesByName(name));
    }

    /**
     * Create a new airline.
     * POST /api/airlines
     */
    @PostMapping
    public ResponseEntity<Airline> createAirline(@Valid @RequestBody Airline airline) {
        Airline created = airlineService.createAirline(airline);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing airline.
     * PUT /api/airlines/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Airline> updateAirline(@PathVariable Long id,
                                                 @Valid @RequestBody Airline airline) {
        Airline updated = airlineService.updateAirline(id, airline);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete an airline.
     * DELETE /api/airlines/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAirline(@PathVariable Long id) {
        airlineService.deleteAirline(id);
        return ResponseEntity.noContent().build();
    }
}
