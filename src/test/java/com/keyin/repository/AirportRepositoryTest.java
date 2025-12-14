package com.keyin.repository;

import com.keyin.domain.Airport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for AirportRepository.
 */
@DataJpaTest
class AirportRepositoryTest {

    @Autowired
    private AirportRepository airportRepository;

    private Airport testAirport;

    @BeforeEach
    void setUp() {
        airportRepository.deleteAll();
        
        testAirport = new Airport();
        testAirport.setCode("YYZ");
        testAirport.setName("Toronto Pearson International Airport");
        testAirport.setCity("Toronto");
        testAirport.setCountry("Canada");
    }

    @Test
    void testSaveAirport() {
        Airport saved = airportRepository.save(testAirport);
        
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCode()).isEqualTo("YYZ");
    }

    @Test
    void testFindByCode() {
        airportRepository.save(testAirport);
        
        Optional<Airport> found = airportRepository.findByCode("YYZ");
        
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Toronto Pearson International Airport");
    }

    @Test
    void testFindByCity() {
        airportRepository.save(testAirport);
        
        List<Airport> airports = airportRepository.findByCity("Toronto");
        
        assertThat(airports).hasSize(1);
        assertThat(airports.get(0).getCode()).isEqualTo("YYZ");
    }

    @Test
    void testFindByCountry() {
        airportRepository.save(testAirport);
        
        List<Airport> airports = airportRepository.findByCountry("Canada");
        
        assertThat(airports).hasSize(1);
        assertThat(airports.get(0).getCity()).isEqualTo("Toronto");
    }

    @Test
    void testExistsByCode() {
        airportRepository.save(testAirport);
        
        boolean exists = airportRepository.existsByCode("YYZ");
        boolean notExists = airportRepository.existsByCode("XXX");
        
        assertThat(exists).isTrue();
        assertThat(notExists).isFalse();
    }

    @Test
    void testSearchByName() {
        airportRepository.save(testAirport);
        
        List<Airport> results = airportRepository.searchByName("pearson");
        
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getCode()).isEqualTo("YYZ");
    }

    @Test
    void testDeleteAirport() {
        Airport saved = airportRepository.save(testAirport);
        airportRepository.deleteById(saved.getId());
        
        Optional<Airport> found = airportRepository.findById(saved.getId());
        
        assertThat(found).isEmpty();
    }
}
