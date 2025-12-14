package com.keyin.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonBackReference;

import java.time.LocalDateTime;

/**
 * Entity representing a Flight in the aviation management system.
 * Flights connect departure and arrival airports, operated by an airline using an aircraft.
 */
@Entity
@Table(name = "flights")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Flight number is required")
    @Column(unique = true, nullable = false)
    private String flightNumber;

    @NotNull(message = "Departure airport is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departure_airport_id", nullable = false)
    @JsonBackReference(value = "airport-departures")
    private Airport departureAirport;

    @NotNull(message = "Arrival airport is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "arrival_airport_id", nullable = false)
    @JsonBackReference(value = "airport-arrivals")
    private Airport arrivalAirport;

    @NotNull(message = "Departure time is required")
    @Column(nullable = false)
    private LocalDateTime departureTime;

    @NotNull(message = "Arrival time is required")
    @Column(nullable = false)
    private LocalDateTime arrivalTime;

    @NotNull(message = "Airline is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "airline_id", nullable = false)
    @JsonBackReference(value = "airline-flights")
    private Airline airline;

    @NotNull(message = "Aircraft is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aircraft_id", nullable = false)
    @JsonBackReference(value = "aircraft-flights")
    private Aircraft aircraft;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FlightStatus status = FlightStatus.SCHEDULED;

    public enum FlightStatus {
        SCHEDULED,
        BOARDING,
        DEPARTED,
        IN_FLIGHT,
        LANDED,
        CANCELLED,
        DELAYED
    }
}
