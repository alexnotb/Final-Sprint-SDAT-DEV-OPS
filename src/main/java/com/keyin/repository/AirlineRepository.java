package com.keyin.repository;

import com.keyin.domain.Airline;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Airline entity.
 * Provides CRUD operations and custom queries for Airline data.
 */
@Repository
public interface AirlineRepository extends JpaRepository<Airline, Long> {

    /**
     * Find an airline by its unique code.
     * @param code the airline code (e.g., "AC", "WS")
     * @return Optional containing the airline if found
     */
    Optional<Airline> findByCode(String code);

    /**
     * Find airlines by country.
     * @param country the country name
     * @return List of airlines from the specified country
     */
    List<Airline> findByCountry(String country);

    /**
     * Check if an airline exists with the given code.
     * @param code the airline code
     * @return true if airline exists, false otherwise
     */
    boolean existsByCode(String code);

    /**
     * Search airlines by name containing the search term (case-insensitive).
     * @param name the search term
     * @return List of matching airlines
     */
    @Query("SELECT a FROM Airline a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Airline> searchByName(String name);
}
