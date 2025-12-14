package com.keyin.repository;

import com.keyin.domain.Aircraft;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Aircraft entity.
 * Provides CRUD operations and custom queries for Aircraft data.
 */
@Repository
public interface AircraftRepository extends JpaRepository<Aircraft, Long> {

    /**
     * Find an aircraft by its registration number.
     * @param registrationNumber the aircraft registration number
     * @return Optional containing the aircraft if found
     */
    Optional<Aircraft> findByRegistrationNumber(String registrationNumber);

    /**
     * Find all aircraft belonging to a specific airline.
     * @param airlineId the airline ID
     * @return List of aircraft
     */
    @Query("SELECT a FROM Aircraft a WHERE a.airline.id = :airlineId")
    List<Aircraft> findByAirlineId(Long airlineId);

    /**
     * Find aircraft by manufacturer.
     * @param manufacturer the manufacturer name
     * @return List of aircraft from the specified manufacturer
     */
    List<Aircraft> findByManufacturer(String manufacturer);

    /**
     * Find aircraft by model.
     * @param model the aircraft model
     * @return List of aircraft of the specified model
     */
    List<Aircraft> findByModel(String model);

    /**
     * Check if an aircraft exists with the given registration number.
     * @param registrationNumber the registration number
     * @return true if aircraft exists, false otherwise
     */
    boolean existsByRegistrationNumber(String registrationNumber);

    /**
     * Find aircraft with capacity greater than or equal to specified value.
     * @param capacity the minimum capacity
     * @return List of aircraft
     */
    List<Aircraft> findByCapacityGreaterThanEqual(Integer capacity);
}
