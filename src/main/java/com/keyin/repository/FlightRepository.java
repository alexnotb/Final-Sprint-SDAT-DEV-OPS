package com.keyin.repository;

import com.keyin.domain.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Flight entity.
 * Provides CRUD operations and custom queries for Flight data.
 */
@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    /**
     * Find a flight by its unique flight number.
     * @param flightNumber the flight number
     * @return Optional containing the flight if found
     */
    Optional<Flight> findByFlightNumber(String flightNumber);

    /**
     * Find flights departing from a specific airport.
     * @param airportId the departure airport ID
     * @return List of flights
     */
    @Query("SELECT f FROM Flight f WHERE f.departureAirport.id = :airportId")
    List<Flight> findByDepartureAirportId(Long airportId);

    /**
     * Find flights arriving at a specific airport.
     * @param airportId the arrival airport ID
     * @return List of flights
     */
    @Query("SELECT f FROM Flight f WHERE f.arrivalAirport.id = :airportId")
    List<Flight> findByArrivalAirportId(Long airportId);

    /**
     * Find flights operated by a specific airline.
     * @param airlineId the airline ID
     * @return List of flights
     */
    @Query("SELECT f FROM Flight f WHERE f.airline.id = :airlineId")
    List<Flight> findByAirlineId(Long airlineId);

    /**
     * Find flights using a specific aircraft.
     * @param aircraftId the aircraft ID
     * @return List of flights
     */
    @Query("SELECT f FROM Flight f WHERE f.aircraft.id = :aircraftId")
    List<Flight> findByAircraftId(Long aircraftId);

    /**
     * Find flights by status.
     * @param status the flight status
     * @return List of flights
     */
    List<Flight> findByStatus(Flight.FlightStatus status);

    /**
     * Find flights departing between specified times.
     * @param start start time
     * @param end end time
     * @return List of flights
     */
    List<Flight> findByDepartureTimeBetween(LocalDateTime start, LocalDateTime end);

    /**
     * Find flights between two airports.
     * @param departureAirportId departure airport ID
     * @param arrivalAirportId arrival airport ID
     * @return List of flights
     */
    @Query("SELECT f FROM Flight f WHERE f.departureAirport.id = :departureAirportId AND f.arrivalAirport.id = :arrivalAirportId")
    List<Flight> findByRoute(Long departureAirportId, Long arrivalAirportId);

    /**
     * Check if a flight exists with the given flight number.
     * @param flightNumber the flight number
     * @return true if flight exists, false otherwise
     */
    boolean existsByFlightNumber(String flightNumber);
}
