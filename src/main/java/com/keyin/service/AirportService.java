package com.keyin.service;

import com.keyin.domain.Airport;
import com.keyin.exception.ResourceAlreadyExistsException;
import com.keyin.exception.ResourceNotFoundException;
import com.keyin.repository.AirportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service class for Airport business logic.
 * Handles operations related to airports including CRUD and search functionality.
 */
@Service
@Transactional
public class AirportService {

    private final AirportRepository airportRepository;

    @Autowired
    public AirportService(AirportRepository airportRepository) {
        this.airportRepository = airportRepository;
    }

    /**
     * Get all airports.
     * @return List of all airports
     */
    public List<Airport> getAllAirports() {
        return airportRepository.findAll();
    }

    /**
     * Get an airport by ID.
     * @param id the airport ID
     * @return the airport
     * @throws ResourceNotFoundException if airport not found
     */
    public Airport getAirportById(Long id) {
        return airportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Airport", id));
    }

    /**
     * Get an airport by code.
     * @param code the airport code
     * @return the airport
     * @throws ResourceNotFoundException if airport not found
     */
    public Airport getAirportByCode(String code) {
        return airportRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Airport", "code", code));
    }

    /**
     * Get airports by city.
     * @param city the city name
     * @return List of airports
     */
    public List<Airport> getAirportsByCity(String city) {
        return airportRepository.findByCity(city);
    }

    /**
     * Get airports by country.
     * @param country the country name
     * @return List of airports
     */
    public List<Airport> getAirportsByCountry(String country) {
        return airportRepository.findByCountry(country);
    }

    /**
     * Search airports by name.
     * @param name the search term
     * @return List of matching airports
     */
    public List<Airport> searchAirportsByName(String name) {
        return airportRepository.searchByName(name);
    }

    /**
     * Create a new airport.
     * @param airport the airport to create
     * @return the created airport
     * @throws ResourceAlreadyExistsException if airport code already exists
     */
    public Airport createAirport(Airport airport) {
        if (airportRepository.existsByCode(airport.getCode())) {
            throw new ResourceAlreadyExistsException("Airport", "code", airport.getCode());
        }
        return airportRepository.save(airport);
    }

    /**
     * Update an existing airport.
     * @param id the airport ID
     * @param airportDetails the updated airport details
     * @return the updated airport
     * @throws ResourceNotFoundException if airport not found
     */
    public Airport updateAirport(Long id, Airport airportDetails) {
        Airport airport = getAirportById(id);

        // Check if code is being changed and if new code already exists
        if (!airport.getCode().equals(airportDetails.getCode()) &&
                airportRepository.existsByCode(airportDetails.getCode())) {
            throw new ResourceAlreadyExistsException("Airport", "code", airportDetails.getCode());
        }

        airport.setCode(airportDetails.getCode());
        airport.setName(airportDetails.getName());
        airport.setCity(airportDetails.getCity());
        airport.setCountry(airportDetails.getCountry());

        return airportRepository.save(airport);
    }

    /**
     * Delete an airport.
     * @param id the airport ID
     * @throws ResourceNotFoundException if airport not found
     */
    public void deleteAirport(Long id) {
        Airport airport = getAirportById(id);
        airportRepository.delete(airport);
    }
}
