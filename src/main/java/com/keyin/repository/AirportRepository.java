package com.keyin.repository;

import com.keyin.domain.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Airport entity.
 * Provides CRUD operations and custom queries for Airport data.
 */
@Repository
public interface AirportRepository extends JpaRepository<Airport, Long> {

    /**
     * Find an airport by its unique code.
     * @param code the airport code (e.g., "YYZ")
     * @return Optional containing the airport if found
     */
    Optional<Airport> findByCode(String code);

    /**
     * Find airports by city name.
     * @param city the city name
     * @return List of airports in the specified city
     */
    List<Airport> findByCity(String city);

    /**
     * Find airports by country.
     * @param country the country name
     * @return List of airports in the specified country
     */
    List<Airport> findByCountry(String country);

    /**
     * Check if an airport exists with the given code.
     * @param code the airport code
     * @return true if airport exists, false otherwise
     */
    boolean existsByCode(String code);

    /**
     * Search airports by name containing the search term (case-insensitive).
     * @param name the search term
     * @return List of matching airports
     */
    @Query("SELECT a FROM Airport a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Airport> searchByName(String name);
}
