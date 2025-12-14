package com.keyin.service;

import com.keyin.domain.Airport;
import com.keyin.exception.ResourceAlreadyExistsException;
import com.keyin.exception.ResourceNotFoundException;
import com.keyin.repository.AirportRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AirportService.
 */
@ExtendWith(MockitoExtension.class)
class AirportServiceTest {

    @Mock
    private AirportRepository airportRepository;

    @InjectMocks
    private AirportService airportService;

    private Airport testAirport;

    @BeforeEach
    void setUp() {
        testAirport = new Airport();
        testAirport.setId(1L);
        testAirport.setCode("YYZ");
        testAirport.setName("Toronto Pearson International Airport");
        testAirport.setCity("Toronto");
        testAirport.setCountry("Canada");
    }

    @Test
    void testGetAllAirports() {
        List<Airport> airports = Arrays.asList(testAirport);
        when(airportRepository.findAll()).thenReturn(airports);

        List<Airport> result = airportService.getAllAirports();

        assertThat(result).hasSize(1);
        verify(airportRepository, times(1)).findAll();
    }

    @Test
    void testGetAirportById_Success() {
        when(airportRepository.findById(1L)).thenReturn(Optional.of(testAirport));

        Airport result = airportService.getAirportById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getCode()).isEqualTo("YYZ");
        verify(airportRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAirportById_NotFound() {
        when(airportRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> airportService.getAirportById(1L))
                .isInstanceOf(ResourceNotFoundException.class);
        
        verify(airportRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAirportByCode_Success() {
        when(airportRepository.findByCode("YYZ")).thenReturn(Optional.of(testAirport));

        Airport result = airportService.getAirportByCode("YYZ");

        assertThat(result).isNotNull();
        assertThat(result.getName()).contains("Toronto");
        verify(airportRepository, times(1)).findByCode("YYZ");
    }

    @Test
    void testCreateAirport_Success() {
        when(airportRepository.existsByCode("YYZ")).thenReturn(false);
        when(airportRepository.save(any(Airport.class))).thenReturn(testAirport);

        Airport result = airportService.createAirport(testAirport);

        assertThat(result).isNotNull();
        assertThat(result.getCode()).isEqualTo("YYZ");
        verify(airportRepository, times(1)).existsByCode("YYZ");
        verify(airportRepository, times(1)).save(testAirport);
    }

    @Test
    void testCreateAirport_AlreadyExists() {
        when(airportRepository.existsByCode("YYZ")).thenReturn(true);

        assertThatThrownBy(() -> airportService.createAirport(testAirport))
                .isInstanceOf(ResourceAlreadyExistsException.class);
        
        verify(airportRepository, times(1)).existsByCode("YYZ");
        verify(airportRepository, never()).save(any());
    }

    @Test
    void testUpdateAirport_Success() {
        Airport updatedDetails = new Airport();
        updatedDetails.setCode("YYZ");
        updatedDetails.setName("Updated Name");
        updatedDetails.setCity("Toronto");
        updatedDetails.setCountry("Canada");

        when(airportRepository.findById(1L)).thenReturn(Optional.of(testAirport));
        when(airportRepository.save(any(Airport.class))).thenReturn(testAirport);

        Airport result = airportService.updateAirport(1L, updatedDetails);

        assertThat(result).isNotNull();
        verify(airportRepository, times(1)).findById(1L);
        verify(airportRepository, times(1)).save(any(Airport.class));
    }

    @Test
    void testDeleteAirport_Success() {
        when(airportRepository.findById(1L)).thenReturn(Optional.of(testAirport));
        doNothing().when(airportRepository).delete(testAirport);

        airportService.deleteAirport(1L);

        verify(airportRepository, times(1)).findById(1L);
        verify(airportRepository, times(1)).delete(testAirport);
    }

    @Test
    void testGetAirportsByCity() {
        List<Airport> airports = Arrays.asList(testAirport);
        when(airportRepository.findByCity("Toronto")).thenReturn(airports);

        List<Airport> result = airportService.getAirportsByCity("Toronto");

        assertThat(result).hasSize(1);
        verify(airportRepository, times(1)).findByCity("Toronto");
    }

    @Test
    void testSearchAirportsByName() {
        List<Airport> airports = Arrays.asList(testAirport);
        when(airportRepository.searchByName("Pearson")).thenReturn(airports);

        List<Airport> result = airportService.searchAirportsByName("Pearson");

        assertThat(result).hasSize(1);
        verify(airportRepository, times(1)).searchByName("Pearson");
    }
}
