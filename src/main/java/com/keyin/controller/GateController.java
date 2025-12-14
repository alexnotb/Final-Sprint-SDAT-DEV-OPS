package com.keyin.controller;

import com.keyin.domain.Gate;
import com.keyin.service.GateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Gate endpoints.
 * Provides CRUD operations and search functionality for gates.
 */
@RestController
@RequestMapping("/api/gates")
@CrossOrigin(origins = "*")
public class GateController {

    private final GateService gateService;

    @Autowired
    public GateController(GateService gateService) {
        this.gateService = gateService;
    }

    /**
     * Get all gates.
     * GET /api/gates
     */
    @GetMapping
    public ResponseEntity<List<Gate>> getAllGates() {
        return ResponseEntity.ok(gateService.getAllGates());
    }

    /**
     * Get a gate by ID.
     * GET /api/gates/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Gate> getGateById(@PathVariable Long id) {
        return ResponseEntity.ok(gateService.getGateById(id));
    }

    /**
     * Get gates by airport.
     * GET /api/gates/airport/{airportId}
     */
    @GetMapping("/airport/{airportId}")
    public ResponseEntity<List<Gate>> getGatesByAirport(@PathVariable Long airportId) {
        return ResponseEntity.ok(gateService.getGatesByAirport(airportId));
    }

    /**
     * Get gates by airport and terminal.
     * GET /api/gates/airport/{airportId}/terminal/{terminal}
     */
    @GetMapping("/airport/{airportId}/terminal/{terminal}")
    public ResponseEntity<List<Gate>> getGatesByAirportAndTerminal(@PathVariable Long airportId,
                                                                   @PathVariable String terminal) {
        return ResponseEntity.ok(gateService.getGatesByAirportAndTerminal(airportId, terminal));
    }

    /**
     * Get gates by terminal.
     * GET /api/gates/terminal/{terminal}
     */
    @GetMapping("/terminal/{terminal}")
    public ResponseEntity<List<Gate>> getGatesByTerminal(@PathVariable String terminal) {
        return ResponseEntity.ok(gateService.getGatesByTerminal(terminal));
    }

    /**
     * Create a new gate.
     * POST /api/gates?airportId={airportId}
     */
    @PostMapping
    public ResponseEntity<Gate> createGate(@Valid @RequestBody Gate gate,
                                           @RequestParam Long airportId) {
        Gate created = gateService.createGate(gate, airportId);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing gate.
     * PUT /api/gates/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Gate> updateGate(@PathVariable Long id,
                                           @Valid @RequestBody Gate gate) {
        Gate updated = gateService.updateGate(id, gate);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete a gate.
     * DELETE /api/gates/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGate(@PathVariable Long id) {
        gateService.deleteGate(id);
        return ResponseEntity.noContent().build();
    }
}
