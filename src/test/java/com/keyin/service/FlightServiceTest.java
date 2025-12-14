package com.keyin.service;

import com.keyin.domain.Flight;
import com.keyin.domain.Airport;
import com.keyin.domain.Airline;
import com.keyin.domain.Aircraft;
import com.keyin.exception.ResourceAlreadyExistsException;
import com.keyin.exception.ResourceNotFoundException;
import com.keyin.repository.FlightRepository;
import com.keyin.repository.AirportRepository;
import com.keyin.repository.AirlineRepository;
import com.keyin.repository.AircraftRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for FlightService.
 */
@ExtendWith(MockitoExtension.class)
class FlightServiceTest {

    @Mock
    private FlightRepository flightRepository;

    @Mock
    private AirportRepository airportRepository;

    @Mock
    private AirlineRepository airlineRepository;

    @Mock
    private AircraftRepository aircraftRepository;

    @InjectMocks
    private FlightService flightService;

    private Flight testFlight;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private Airline airline;
    private Aircraft aircraft;

    @BeforeEach
    void setUp() {
        departureAirport = new Airport();
        departureAirport.setId(1L);
        departureAirport.setCode("YYZ");

        arrivalAirport = new Airport();
        arrivalAirport.setId(2L);
        arrivalAirport.setCode("YVR");

        airline = new Airline();
        airline.setId(1L);
        airline.setCode("AC");

        aircraft = new Aircraft();
        aircraft.setId(1L);
        aircraft.setRegistrationNumber("C-GXYZ");

        testFlight = new Flight();
        testFlight.setId(1L);
        testFlight.setFlightNumber("AC100");
        testFlight.setDepartureAirport(departureAirport);
        testFlight.setArrivalAirport(arrivalAirport);
        testFlight.setAirline(airline);
        testFlight.setAircraft(aircraft);
        testFlight.setDepartureTime(LocalDateTime.now().plusDays(1));
        testFlight.setArrivalTime(LocalDateTime.now().plusDays(1).plusHours(5));
        testFlight.setStatus(Flight.FlightStatus.SCHEDULED);
    }

    @Test
    void testGetAllFlights() {
        List<Flight> flights = Arrays.asList(testFlight);
        when(flightRepository.findAll()).thenReturn(flights);

        List<Flight> result = flightService.getAllFlights();

        assertThat(result).hasSize(1);
        verify(flightRepository, times(1)).findAll();
    }

    @Test
    void testGetFlightById_Success() {
        when(flightRepository.findById(1L)).thenReturn(Optional.of(testFlight));

        Flight result = flightService.getFlightById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getFlightNumber()).isEqualTo("AC100");
        verify(flightRepository, times(1)).findById(1L);
    }

    @Test
    void testGetFlightById_NotFound() {
        when(flightRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> flightService.getFlightById(1L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void testCreateFlight_Success() {
        when(flightRepository.existsByFlightNumber("AC100")).thenReturn(false);
        when(airportRepository.findById(1L)).thenReturn(Optional.of(departureAirport));
        when(airportRepository.findById(2L)).thenReturn(Optional.of(arrivalAirport));
        when(airlineRepository.findById(1L)).thenReturn(Optional.of(airline));
        when(aircraftRepository.findById(1L)).thenReturn(Optional.of(aircraft));
        when(flightRepository.save(any(Flight.class))).thenReturn(testFlight);

        Flight result = flightService.createFlight(testFlight, 1L, 2L, 1L, 1L);

        assertThat(result).isNotNull();
        assertThat(result.getFlightNumber()).isEqualTo("AC100");
        verify(flightRepository, times(1)).save(any(Flight.class));
    }

    @Test
    void testCreateFlight_AlreadyExists() {
        when(flightRepository.existsByFlightNumber("AC100")).thenReturn(true);

        assertThatThrownBy(() -> flightService.createFlight(testFlight, 1L, 2L, 1L, 1L))
                .isInstanceOf(ResourceAlreadyExistsException.class);

        verify(flightRepository, never()).save(any());
    }

    @Test
    void testUpdateFlightStatus() {
        when(flightRepository.findById(1L)).thenReturn(Optional.of(testFlight));
        when(flightRepository.save(any(Flight.class))).thenReturn(testFlight);

        Flight result = flightService.updateFlightStatus(1L, Flight.FlightStatus.DEPARTED);

        assertThat(result).isNotNull();
        verify(flightRepository, times(1)).save(any(Flight.class));
    }

    @Test
    void testGetFlightsByDepartureAirport() {
        List<Flight> flights = Arrays.asList(testFlight);
        when(flightRepository.findByDepartureAirportId(1L)).thenReturn(flights);

        List<Flight> result = flightService.getFlightsByDepartureAirport(1L);

        assertThat(result).hasSize(1);
        verify(flightRepository, times(1)).findByDepartureAirportId(1L);
    }

    @Test
    void testGetFlightsByStatus() {
        List<Flight> flights = Arrays.asList(testFlight);
        when(flightRepository.findByStatus(Flight.FlightStatus.SCHEDULED)).thenReturn(flights);

        List<Flight> result = flightService.getFlightsByStatus(Flight.FlightStatus.SCHEDULED);

        assertThat(result).hasSize(1);
        verify(flightRepository, times(1)).findByStatus(Flight.FlightStatus.SCHEDULED);
    }

    @Test
    void testDeleteFlight() {
        when(flightRepository.findById(1L)).thenReturn(Optional.of(testFlight));
        doNothing().when(flightRepository).delete(testFlight);

        flightService.deleteFlight(1L);

        verify(flightRepository, times(1)).delete(testFlight);
    }
}
