package com.keyin.controller;

import com.keyin.domain.Flight;
import com.keyin.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Flight endpoints.
 * Provides CRUD operations and search functionality for flights.
 */
@RestController
@RequestMapping("/api/flights")
@CrossOrigin(origins = "*")
public class FlightController {

    private final FlightService flightService;

    @Autowired
    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    /**
     * Get all flights.
     * GET /api/flights
     */
    @GetMapping
    public ResponseEntity<List<Flight>> getAllFlights() {
        return ResponseEntity.ok(flightService.getAllFlights());
    }

    /**
     * Get a flight by ID.
     * GET /api/flights/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable Long id) {
        return ResponseEntity.ok(flightService.getFlightById(id));
    }

    /**
     * Get a flight by flight number.
     * GET /api/flights/number/{flightNumber}
     */
    @GetMapping("/number/{flightNumber}")
    public ResponseEntity<Flight> getFlightByFlightNumber(@PathVariable String flightNumber) {
        return ResponseEntity.ok(flightService.getFlightByFlightNumber(flightNumber));
    }

    /**
     * Get flights by departure airport.
     * GET /api/flights/departure/{airportId}
     */
    @GetMapping("/departure/{airportId}")
    public ResponseEntity<List<Flight>> getFlightsByDepartureAirport(@PathVariable Long airportId) {
        return ResponseEntity.ok(flightService.getFlightsByDepartureAirport(airportId));
    }

    /**
     * Get flights by arrival airport.
     * GET /api/flights/arrival/{airportId}
     */
    @GetMapping("/arrival/{airportId}")
    public ResponseEntity<List<Flight>> getFlightsByArrivalAirport(@PathVariable Long airportId) {
        return ResponseEntity.ok(flightService.getFlightsByArrivalAirport(airportId));
    }

    /**
     * Get flights by airline.
     * GET /api/flights/airline/{airlineId}
     */
    @GetMapping("/airline/{airlineId}")
    public ResponseEntity<List<Flight>> getFlightsByAirline(@PathVariable Long airlineId) {
        return ResponseEntity.ok(flightService.getFlightsByAirline(airlineId));
    }

    /**
     * Get flights by status.
     * GET /api/flights/status/{status}
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Flight>> getFlightsByStatus(@PathVariable Flight.FlightStatus status) {
        return ResponseEntity.ok(flightService.getFlightsByStatus(status));
    }

    /**
     * Get flights by route.
     * GET /api/flights/route?departure={departureId}&arrival={arrivalId}
     */
    @GetMapping("/route")
    public ResponseEntity<List<Flight>> getFlightsByRoute(@RequestParam Long departure,
                                                          @RequestParam Long arrival) {
        return ResponseEntity.ok(flightService.getFlightsByRoute(departure, arrival));
    }

    /**
     * Create a new flight.
     * POST /api/flights?departureAirportId={id}&arrivalAirportId={id}&airlineId={id}&aircraftId={id}
     */
    @PostMapping
    public ResponseEntity<Flight> createFlight(@Valid @RequestBody Flight flight,
                                               @RequestParam Long departureAirportId,
                                               @RequestParam Long arrivalAirportId,
                                               @RequestParam Long airlineId,
                                               @RequestParam Long aircraftId) {
        Flight created = flightService.createFlight(flight, departureAirportId, arrivalAirportId,
                                                    airlineId, aircraftId);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing flight.
     * PUT /api/flights/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Flight> updateFlight(@PathVariable Long id,
                                               @Valid @RequestBody Flight flight) {
        Flight updated = flightService.updateFlight(id, flight);
        return ResponseEntity.ok(updated);
    }

    /**
     * Update flight status.
     * PATCH /api/flights/{id}/status?status={status}
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<Flight> updateFlightStatus(@PathVariable Long id,
                                                     @RequestParam Flight.FlightStatus status) {
        Flight updated = flightService.updateFlightStatus(id, status);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete a flight.
     * DELETE /api/flights/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
        return ResponseEntity.noContent().build();
    }
}
