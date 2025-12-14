package com.keyin.repository;

import com.keyin.domain.Gate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Gate entity.
 * Provides CRUD operations and custom queries for Gate data.
 */
@Repository
public interface GateRepository extends JpaRepository<Gate, Long> {

    /**
     * Find all gates at a specific airport.
     * @param airportId the airport ID
     * @return List of gates
     */
    @Query("SELECT g FROM Gate g WHERE g.airport.id = :airportId")
    List<Gate> findByAirportId(Long airportId);

    /**
     * Find gates by terminal at a specific airport.
     * @param airportId the airport ID
     * @param terminal the terminal name
     * @return List of gates
     */
    @Query("SELECT g FROM Gate g WHERE g.airport.id = :airportId AND g.terminal = :terminal")
    List<Gate> findByAirportIdAndTerminal(Long airportId, String terminal);

    /**
     * Find a gate by gate number at a specific airport.
     * @param airportId the airport ID
     * @param gateNumber the gate number
     * @return Optional containing the gate if found
     */
    @Query("SELECT g FROM Gate g WHERE g.airport.id = :airportId AND g.gateNumber = :gateNumber")
    Optional<Gate> findByAirportIdAndGateNumber(Long airportId, String gateNumber);

    /**
     * Find all gates in a specific terminal.
     * @param terminal the terminal name
     * @return List of gates
     */
    List<Gate> findByTerminal(String terminal);
}
