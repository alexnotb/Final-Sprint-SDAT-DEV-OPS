package com.keyin.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing an Airline in the aviation management system.
 * Airlines operate multiple aircraft and flights.
 */
@Entity
@Table(name = "airlines")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Airline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Airline code is required")
    @Size(min = 2, max = 3, message = "Airline code must be 2-3 characters")
    @Column(unique = true, nullable = false, length = 3)
    private String code;

    @NotBlank(message = "Airline name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Country is required")
    @Column(nullable = false)
    private String country;

    @OneToMany(mappedBy = "airline", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "airline-aircraft")
    private List<Aircraft> aircraftFleet = new ArrayList<>();

    @OneToMany(mappedBy = "airline")
    @JsonManagedReference(value = "airline-flights")
    private List<Flight> flights = new ArrayList<>();
}
