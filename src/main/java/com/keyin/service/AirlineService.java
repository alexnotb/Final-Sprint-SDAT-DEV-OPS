package com.keyin.service;

import com.keyin.domain.Airline;
import com.keyin.exception.ResourceAlreadyExistsException;
import com.keyin.exception.ResourceNotFoundException;
import com.keyin.repository.AirlineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service class for Airline business logic.
 * Handles operations related to airlines including CRUD and search functionality.
 */
@Service
@Transactional
public class AirlineService {

    private final AirlineRepository airlineRepository;

    @Autowired
    public AirlineService(AirlineRepository airlineRepository) {
        this.airlineRepository = airlineRepository;
    }

    /**
     * Get all airlines.
     * @return List of all airlines
     */
    public List<Airline> getAllAirlines() {
        return airlineRepository.findAll();
    }

    /**
     * Get an airline by ID.
     * @param id the airline ID
     * @return the airline
     * @throws ResourceNotFoundException if airline not found
     */
    public Airline getAirlineById(Long id) {
        return airlineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Airline", id));
    }

    /**
     * Get an airline by code.
     * @param code the airline code
     * @return the airline
     * @throws ResourceNotFoundException if airline not found
     */
    public Airline getAirlineByCode(String code) {
        return airlineRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Airline", "code", code));
    }

    /**
     * Get airlines by country.
     * @param country the country name
     * @return List of airlines
     */
    public List<Airline> getAirlinesByCountry(String country) {
        return airlineRepository.findByCountry(country);
    }

    /**
     * Search airlines by name.
     * @param name the search term
     * @return List of matching airlines
     */
    public List<Airline> searchAirlinesByName(String name) {
        return airlineRepository.searchByName(name);
    }

    /**
     * Create a new airline.
     * @param airline the airline to create
     * @return the created airline
     * @throws ResourceAlreadyExistsException if airline code already exists
     */
    public Airline createAirline(Airline airline) {
        if (airlineRepository.existsByCode(airline.getCode())) {
            throw new ResourceAlreadyExistsException("Airline", "code", airline.getCode());
        }
        return airlineRepository.save(airline);
    }

    /**
     * Update an existing airline.
     * @param id the airline ID
     * @param airlineDetails the updated airline details
     * @return the updated airline
     * @throws ResourceNotFoundException if airline not found
     */
    public Airline updateAirline(Long id, Airline airlineDetails) {
        Airline airline = getAirlineById(id);

        // Check if code is being changed and if new code already exists
        if (!airline.getCode().equals(airlineDetails.getCode()) &&
                airlineRepository.existsByCode(airlineDetails.getCode())) {
            throw new ResourceAlreadyExistsException("Airline", "code", airlineDetails.getCode());
        }

        airline.setCode(airlineDetails.getCode());
        airline.setName(airlineDetails.getName());
        airline.setCountry(airlineDetails.getCountry());

        return airlineRepository.save(airline);
    }

    /**
     * Delete an airline.
     * @param id the airline ID
     * @throws ResourceNotFoundException if airline not found
     */
    public void deleteAirline(Long id) {
        Airline airline = getAirlineById(id);
        airlineRepository.delete(airline);
    }
}
