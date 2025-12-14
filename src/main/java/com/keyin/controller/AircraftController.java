package com.keyin.controller;

import com.keyin.domain.Aircraft;
import com.keyin.service.AircraftService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Aircraft endpoints.
 * Provides CRUD operations and search functionality for aircraft.
 */
@RestController
@RequestMapping("/api/aircraft")
@CrossOrigin(origins = "*")
public class AircraftController {

    private final AircraftService aircraftService;

    @Autowired
    public AircraftController(AircraftService aircraftService) {
        this.aircraftService = aircraftService;
    }

    /**
     * Get all aircraft.
     * GET /api/aircraft
     */
    @GetMapping
    public ResponseEntity<List<Aircraft>> getAllAircraft() {
        return ResponseEntity.ok(aircraftService.getAllAircraft());
    }

    /**
     * Get an aircraft by ID.
     * GET /api/aircraft/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Aircraft> getAircraftById(@PathVariable Long id) {
        return ResponseEntity.ok(aircraftService.getAircraftById(id));
    }

    /**
     * Get an aircraft by registration number.
     * GET /api/aircraft/registration/{registrationNumber}
     */
    @GetMapping("/registration/{registrationNumber}")
    public ResponseEntity<Aircraft> getAircraftByRegistrationNumber(@PathVariable String registrationNumber) {
        return ResponseEntity.ok(aircraftService.getAircraftByRegistrationNumber(registrationNumber));
    }

    /**
     * Get aircraft by airline.
     * GET /api/aircraft/airline/{airlineId}
     */
    @GetMapping("/airline/{airlineId}")
    public ResponseEntity<List<Aircraft>> getAircraftByAirline(@PathVariable Long airlineId) {
        return ResponseEntity.ok(aircraftService.getAircraftByAirline(airlineId));
    }

    /**
     * Get aircraft by manufacturer.
     * GET /api/aircraft/manufacturer/{manufacturer}
     */
    @GetMapping("/manufacturer/{manufacturer}")
    public ResponseEntity<List<Aircraft>> getAircraftByManufacturer(@PathVariable String manufacturer) {
        return ResponseEntity.ok(aircraftService.getAircraftByManufacturer(manufacturer));
    }

    /**
     * Get aircraft by model.
     * GET /api/aircraft/model/{model}
     */
    @GetMapping("/model/{model}")
    public ResponseEntity<List<Aircraft>> getAircraftByModel(@PathVariable String model) {
        return ResponseEntity.ok(aircraftService.getAircraftByModel(model));
    }

    /**
     * Create a new aircraft.
     * POST /api/aircraft?airlineId={airlineId}
     */
    @PostMapping
    public ResponseEntity<Aircraft> createAircraft(@Valid @RequestBody Aircraft aircraft,
                                                   @RequestParam Long airlineId) {
        Aircraft created = aircraftService.createAircraft(aircraft, airlineId);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing aircraft.
     * PUT /api/aircraft/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Aircraft> updateAircraft(@PathVariable Long id,
                                                   @Valid @RequestBody Aircraft aircraft) {
        Aircraft updated = aircraftService.updateAircraft(id, aircraft);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete an aircraft.
     * DELETE /api/aircraft/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAircraft(@PathVariable Long id) {
        aircraftService.deleteAircraft(id);
        return ResponseEntity.noContent().build();
    }
}
