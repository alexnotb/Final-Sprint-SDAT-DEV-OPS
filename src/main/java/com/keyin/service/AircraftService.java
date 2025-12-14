package com.keyin.service;

import com.keyin.domain.Aircraft;
import com.keyin.domain.Airline;
import com.keyin.exception.ResourceAlreadyExistsException;
import com.keyin.exception.ResourceNotFoundException;
import com.keyin.repository.AircraftRepository;
import com.keyin.repository.AirlineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service class for Aircraft business logic.
 * Handles operations related to aircraft including CRUD and search functionality.
 */
@Service
@Transactional
public class AircraftService {

    private final AircraftRepository aircraftRepository;
    private final AirlineRepository airlineRepository;

    @Autowired
    public AircraftService(AircraftRepository aircraftRepository, AirlineRepository airlineRepository) {
        this.aircraftRepository = aircraftRepository;
        this.airlineRepository = airlineRepository;
    }

    /**
     * Get all aircraft.
     * @return List of all aircraft
     */
    public List<Aircraft> getAllAircraft() {
        return aircraftRepository.findAll();
    }

    /**
     * Get an aircraft by ID.
     * @param id the aircraft ID
     * @return the aircraft
     * @throws ResourceNotFoundException if aircraft not found
     */
    public Aircraft getAircraftById(Long id) {
        return aircraftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft", id));
    }

    /**
     * Get an aircraft by registration number.
     * @param registrationNumber the registration number
     * @return the aircraft
     * @throws ResourceNotFoundException if aircraft not found
     */
    public Aircraft getAircraftByRegistrationNumber(String registrationNumber) {
        return aircraftRepository.findByRegistrationNumber(registrationNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft", "registrationNumber", registrationNumber));
    }

    /**
     * Get aircraft by airline.
     * @param airlineId the airline ID
     * @return List of aircraft
     */
    public List<Aircraft> getAircraftByAirline(Long airlineId) {
        return aircraftRepository.findByAirlineId(airlineId);
    }

    /**
     * Get aircraft by manufacturer.
     * @param manufacturer the manufacturer name
     * @return List of aircraft
     */
    public List<Aircraft> getAircraftByManufacturer(String manufacturer) {
        return aircraftRepository.findByManufacturer(manufacturer);
    }

    /**
     * Get aircraft by model.
     * @param model the aircraft model
     * @return List of aircraft
     */
    public List<Aircraft> getAircraftByModel(String model) {
        return aircraftRepository.findByModel(model);
    }

    /**
     * Create a new aircraft.
     * @param aircraft the aircraft to create
     * @param airlineId the airline ID
     * @return the created aircraft
     * @throws ResourceAlreadyExistsException if registration number already exists
     * @throws ResourceNotFoundException if airline not found
     */
    public Aircraft createAircraft(Aircraft aircraft, Long airlineId) {
        if (aircraftRepository.existsByRegistrationNumber(aircraft.getRegistrationNumber())) {
            throw new ResourceAlreadyExistsException("Aircraft", "registrationNumber", aircraft.getRegistrationNumber());
        }

        Airline airline = airlineRepository.findById(airlineId)
                .orElseThrow(() -> new ResourceNotFoundException("Airline", airlineId));

        aircraft.setAirline(airline);
        return aircraftRepository.save(aircraft);
    }

    /**
     * Update an existing aircraft.
     * @param id the aircraft ID
     * @param aircraftDetails the updated aircraft details
     * @return the updated aircraft
     * @throws ResourceNotFoundException if aircraft not found
     */
    public Aircraft updateAircraft(Long id, Aircraft aircraftDetails) {
        Aircraft aircraft = getAircraftById(id);

        // Check if registration number is being changed and if new number already exists
        if (!aircraft.getRegistrationNumber().equals(aircraftDetails.getRegistrationNumber()) &&
                aircraftRepository.existsByRegistrationNumber(aircraftDetails.getRegistrationNumber())) {
            throw new ResourceAlreadyExistsException("Aircraft", "registrationNumber", aircraftDetails.getRegistrationNumber());
        }

        aircraft.setRegistrationNumber(aircraftDetails.getRegistrationNumber());
        aircraft.setModel(aircraftDetails.getModel());
        aircraft.setManufacturer(aircraftDetails.getManufacturer());
        aircraft.setCapacity(aircraftDetails.getCapacity());

        return aircraftRepository.save(aircraft);
    }

    /**
     * Delete an aircraft.
     * @param id the aircraft ID
     * @throws ResourceNotFoundException if aircraft not found
     */
    public void deleteAircraft(Long id) {
        Aircraft aircraft = getAircraftById(id);
        aircraftRepository.delete(aircraft);
    }
}
