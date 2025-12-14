package com.keyin.service;

import com.keyin.domain.Aircraft;
import com.keyin.domain.Airline;
import com.keyin.domain.Airport;
import com.keyin.domain.Flight;
import com.keyin.exception.ResourceAlreadyExistsException;
import com.keyin.exception.ResourceNotFoundException;
import com.keyin.repository.AircraftRepository;
import com.keyin.repository.AirlineRepository;
import com.keyin.repository.AirportRepository;
import com.keyin.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service class for Flight business logic.
 * Handles operations related to flights including CRUD and search functionality.
 */
@Service
@Transactional
public class FlightService {

    private final FlightRepository flightRepository;
    private final AirportRepository airportRepository;
    private final AirlineRepository airlineRepository;
    private final AircraftRepository aircraftRepository;

    @Autowired
    public FlightService(FlightRepository flightRepository,
                        AirportRepository airportRepository,
                        AirlineRepository airlineRepository,
                        AircraftRepository aircraftRepository) {
        this.flightRepository = flightRepository;
        this.airportRepository = airportRepository;
        this.airlineRepository = airlineRepository;
        this.aircraftRepository = aircraftRepository;
    }

    /**
     * Get all flights.
     * @return List of all flights
     */
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    /**
     * Get a flight by ID.
     * @param id the flight ID
     * @return the flight
     * @throws ResourceNotFoundException if flight not found
     */
    public Flight getFlightById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight", id));
    }

    /**
     * Get a flight by flight number.
     * @param flightNumber the flight number
     * @return the flight
     * @throws ResourceNotFoundException if flight not found
     */
    public Flight getFlightByFlightNumber(String flightNumber) {
        return flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Flight", "flightNumber", flightNumber));
    }

    /**
     * Get flights by departure airport.
     * @param airportId the departure airport ID
     * @return List of flights
     */
    public List<Flight> getFlightsByDepartureAirport(Long airportId) {
        return flightRepository.findByDepartureAirportId(airportId);
    }

    /**
     * Get flights by arrival airport.
     * @param airportId the arrival airport ID
     * @return List of flights
     */
    public List<Flight> getFlightsByArrivalAirport(Long airportId) {
        return flightRepository.findByArrivalAirportId(airportId);
    }

    /**
     * Get flights by airline.
     * @param airlineId the airline ID
     * @return List of flights
     */
    public List<Flight> getFlightsByAirline(Long airlineId) {
        return flightRepository.findByAirlineId(airlineId);
    }

    /**
     * Get flights by status.
     * @param status the flight status
     * @return List of flights
     */
    public List<Flight> getFlightsByStatus(Flight.FlightStatus status) {
        return flightRepository.findByStatus(status);
    }

    /**
     * Get flights by route.
     * @param departureAirportId departure airport ID
     * @param arrivalAirportId arrival airport ID
     * @return List of flights
     */
    public List<Flight> getFlightsByRoute(Long departureAirportId, Long arrivalAirportId) {
        return flightRepository.findByRoute(departureAirportId, arrivalAirportId);
    }

    /**
     * Create a new flight.
     * @param flight the flight to create
     * @param departureAirportId departure airport ID
     * @param arrivalAirportId arrival airport ID
     * @param airlineId airline ID
     * @param aircraftId aircraft ID
     * @return the created flight
     * @throws ResourceAlreadyExistsException if flight number already exists
     * @throws ResourceNotFoundException if related entities not found
     */
    public Flight createFlight(Flight flight, Long departureAirportId, Long arrivalAirportId,
                              Long airlineId, Long aircraftId) {
        if (flightRepository.existsByFlightNumber(flight.getFlightNumber())) {
            throw new ResourceAlreadyExistsException("Flight", "flightNumber", flight.getFlightNumber());
        }

        Airport departureAirport = airportRepository.findById(departureAirportId)
                .orElseThrow(() -> new ResourceNotFoundException("Departure Airport", departureAirportId));

        Airport arrivalAirport = airportRepository.findById(arrivalAirportId)
                .orElseThrow(() -> new ResourceNotFoundException("Arrival Airport", arrivalAirportId));

        Airline airline = airlineRepository.findById(airlineId)
                .orElseThrow(() -> new ResourceNotFoundException("Airline", airlineId));

        Aircraft aircraft = aircraftRepository.findById(aircraftId)
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft", aircraftId));

        flight.setDepartureAirport(departureAirport);
        flight.setArrivalAirport(arrivalAirport);
        flight.setAirline(airline);
        flight.setAircraft(aircraft);

        return flightRepository.save(flight);
    }

    /**
     * Update an existing flight.
     * @param id the flight ID
     * @param flightDetails the updated flight details
     * @return the updated flight
     * @throws ResourceNotFoundException if flight not found
     */
    public Flight updateFlight(Long id, Flight flightDetails) {
        Flight flight = getFlightById(id);

        // Check if flight number is being changed and if new number already exists
        if (!flight.getFlightNumber().equals(flightDetails.getFlightNumber()) &&
                flightRepository.existsByFlightNumber(flightDetails.getFlightNumber())) {
            throw new ResourceAlreadyExistsException("Flight", "flightNumber", flightDetails.getFlightNumber());
        }

        flight.setFlightNumber(flightDetails.getFlightNumber());
        flight.setDepartureTime(flightDetails.getDepartureTime());
        flight.setArrivalTime(flightDetails.getArrivalTime());
        flight.setStatus(flightDetails.getStatus());

        return flightRepository.save(flight);
    }

    /**
     * Update flight status.
     * @param id the flight ID
     * @param status the new status
     * @return the updated flight
     * @throws ResourceNotFoundException if flight not found
     */
    public Flight updateFlightStatus(Long id, Flight.FlightStatus status) {
        Flight flight = getFlightById(id);
        flight.setStatus(status);
        return flightRepository.save(flight);
    }

    /**
     * Delete a flight.
     * @param id the flight ID
     * @throws ResourceNotFoundException if flight not found
     */
    public void deleteFlight(Long id) {
        Flight flight = getFlightById(id);
        flightRepository.delete(flight);
    }
}
