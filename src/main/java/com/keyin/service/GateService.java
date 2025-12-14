package com.keyin.service;

import com.keyin.domain.Airport;
import com.keyin.domain.Gate;
import com.keyin.exception.ResourceNotFoundException;
import com.keyin.repository.AirportRepository;
import com.keyin.repository.GateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service class for Gate business logic.
 * Handles operations related to gates including CRUD and search functionality.
 */
@Service
@Transactional
public class GateService {

    private final GateRepository gateRepository;
    private final AirportRepository airportRepository;

    @Autowired
    public GateService(GateRepository gateRepository, AirportRepository airportRepository) {
        this.gateRepository = gateRepository;
        this.airportRepository = airportRepository;
    }

    /**
     * Get all gates.
     * @return List of all gates
     */
    public List<Gate> getAllGates() {
        return gateRepository.findAll();
    }

    /**
     * Get a gate by ID.
     * @param id the gate ID
     * @return the gate
     * @throws ResourceNotFoundException if gate not found
     */
    public Gate getGateById(Long id) {
        return gateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gate", id));
    }

    /**
     * Get gates by airport.
     * @param airportId the airport ID
     * @return List of gates
     */
    public List<Gate> getGatesByAirport(Long airportId) {
        return gateRepository.findByAirportId(airportId);
    }

    /**
     * Get gates by airport and terminal.
     * @param airportId the airport ID
     * @param terminal the terminal name
     * @return List of gates
     */
    public List<Gate> getGatesByAirportAndTerminal(Long airportId, String terminal) {
        return gateRepository.findByAirportIdAndTerminal(airportId, terminal);
    }

    /**
     * Get gates by terminal.
     * @param terminal the terminal name
     * @return List of gates
     */
    public List<Gate> getGatesByTerminal(String terminal) {
        return gateRepository.findByTerminal(terminal);
    }

    /**
     * Create a new gate.
     * @param gate the gate to create
     * @param airportId the airport ID
     * @return the created gate
     * @throws ResourceNotFoundException if airport not found
     */
    public Gate createGate(Gate gate, Long airportId) {
        Airport airport = airportRepository.findById(airportId)
                .orElseThrow(() -> new ResourceNotFoundException("Airport", airportId));

        gate.setAirport(airport);
        return gateRepository.save(gate);
    }

    /**
     * Update an existing gate.
     * @param id the gate ID
     * @param gateDetails the updated gate details
     * @return the updated gate
     * @throws ResourceNotFoundException if gate not found
     */
    public Gate updateGate(Long id, Gate gateDetails) {
        Gate gate = getGateById(id);

        gate.setGateNumber(gateDetails.getGateNumber());
        gate.setTerminal(gateDetails.getTerminal());

        return gateRepository.save(gate);
    }

    /**
     * Delete a gate.
     * @param id the gate ID
     * @throws ResourceNotFoundException if gate not found
     */
    public void deleteGate(Long id) {
        Gate gate = getGateById(id);
        gateRepository.delete(gate);
    }
}
