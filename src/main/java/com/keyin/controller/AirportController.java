package com.keyin.controller;

import com.keyin.domain.Airport;
import com.keyin.service.AirportService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Airport endpoints.
 * Provides CRUD operations and search functionality for airports.
 */
@RestController
@RequestMapping("/api/airports")
@CrossOrigin(origins = "*")
public class AirportController {

    private final AirportService airportService;

    @Autowired
    public AirportController(AirportService airportService) {
        this.airportService = airportService;
    }

    /**
     * Get all airports.
     * GET /api/airports
     */
    @GetMapping
    public ResponseEntity<List<Airport>> getAllAirports() {
        return ResponseEntity.ok(airportService.getAllAirports());
    }

    /**
     * Get an airport by ID.
     * GET /api/airports/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Airport> getAirportById(@PathVariable Long id) {
        return ResponseEntity.ok(airportService.getAirportById(id));
    }

    /**
     * Get an airport by code.
     * GET /api/airports/code/{code}
     */
    @GetMapping("/code/{code}")
    public ResponseEntity<Airport> getAirportByCode(@PathVariable String code) {
        return ResponseEntity.ok(airportService.getAirportByCode(code));
    }

    /**
     * Get airports by city.
     * GET /api/airports/city/{city}
     */
    @GetMapping("/city/{city}")
    public ResponseEntity<List<Airport>> getAirportsByCity(@PathVariable String city) {
        return ResponseEntity.ok(airportService.getAirportsByCity(city));
    }

    /**
     * Get airports by country.
     * GET /api/airports/country/{country}
     */
    @GetMapping("/country/{country}")
    public ResponseEntity<List<Airport>> getAirportsByCountry(@PathVariable String country) {
        return ResponseEntity.ok(airportService.getAirportsByCountry(country));
    }

    /**
     * Search airports by name.
     * GET /api/airports/search?name={name}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Airport>> searchAirports(@RequestParam String name) {
        return ResponseEntity.ok(airportService.searchAirportsByName(name));
    }

    /**
     * Create a new airport.
     * POST /api/airports
     */
    @PostMapping
    public ResponseEntity<Airport> createAirport(@Valid @RequestBody Airport airport) {
        Airport created = airportService.createAirport(airport);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing airport.
     * PUT /api/airports/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Airport> updateAirport(@PathVariable Long id,
                                                 @Valid @RequestBody Airport airport) {
        Airport updated = airportService.updateAirport(id, airport);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete an airport.
     * DELETE /api/airports/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAirport(@PathVariable Long id) {
        airportService.deleteAirport(id);
        return ResponseEntity.noContent().build();
    }
}
