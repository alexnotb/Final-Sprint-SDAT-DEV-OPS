package com.keyin.controller;

import com.keyin.domain.Airport;
import com.keyin.service.AirportService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for AirportController.
 */
@WebMvcTest(AirportController.class)
class AirportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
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
    void testGetAllAirports() throws Exception {
        List<Airport> airports = Arrays.asList(testAirport);
        when(airportService.getAllAirports()).thenReturn(airports);

        mockMvc.perform(get("/api/airports"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value("YYZ"))
                .andExpect(jsonPath("$[0].name").value("Toronto Pearson International Airport"));

        verify(airportService, times(1)).getAllAirports();
    }

    @Test
    void testGetAirportById() throws Exception {
        when(airportService.getAirportById(1L)).thenReturn(testAirport);

        mockMvc.perform(get("/api/airports/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("YYZ"))
                .andExpect(jsonPath("$.city").value("Toronto"));

        verify(airportService, times(1)).getAirportById(1L);
    }

    @Test
    void testGetAirportByCode() throws Exception {
        when(airportService.getAirportByCode("YYZ")).thenReturn(testAirport);

        mockMvc.perform(get("/api/airports/code/YYZ"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Toronto Pearson International Airport"));

        verify(airportService, times(1)).getAirportByCode("YYZ");
    }

    @Test
    void testCreateAirport() throws Exception {
        when(airportService.createAirport(any(Airport.class))).thenReturn(testAirport);

        mockMvc.perform(post("/api/airports")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testAirport)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("YYZ"));

        verify(airportService, times(1)).createAirport(any(Airport.class));
    }

    @Test
    void testUpdateAirport() throws Exception {
        when(airportService.updateAirport(eq(1L), any(Airport.class))).thenReturn(testAirport);

        mockMvc.perform(put("/api/airports/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testAirport)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("YYZ"));

        verify(airportService, times(1)).updateAirport(eq(1L), any(Airport.class));
    }

    @Test
    void testDeleteAirport() throws Exception {
        doNothing().when(airportService).deleteAirport(1L);

        mockMvc.perform(delete("/api/airports/1"))
                .andExpect(status().isNoContent());

        verify(airportService, times(1)).deleteAirport(1L);
    }

    @Test
    void testGetAirportsByCity() throws Exception {
        List<Airport> airports = Arrays.asList(testAirport);
        when(airportService.getAirportsByCity("Toronto")).thenReturn(airports);

        mockMvc.perform(get("/api/airports/city/Toronto"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].city").value("Toronto"));

        verify(airportService, times(1)).getAirportsByCity("Toronto");
    }

    @Test
    void testSearchAirports() throws Exception {
        List<Airport> airports = Arrays.asList(testAirport);
        when(airportService.searchAirportsByName("Pearson")).thenReturn(airports);

        mockMvc.perform(get("/api/airports/search")
                        .param("name", "Pearson"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Toronto Pearson International Airport"));

        verify(airportService, times(1)).searchAirportsByName("Pearson");
    }

    @Test
    void testCreateAirport_ValidationError() throws Exception {
        Airport invalidAirport = new Airport();
        invalidAirport.setCode("YY"); // Invalid: should be 3 characters
        invalidAirport.setName("Test Airport");

        mockMvc.perform(post("/api/airports")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidAirport)))
                .andExpect(status().isBadRequest());

        verify(airportService, never()).createAirport(any());
    }
}
