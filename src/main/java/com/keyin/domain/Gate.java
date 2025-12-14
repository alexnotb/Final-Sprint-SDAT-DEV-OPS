package com.keyin.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonBackReference;

/**
 * Entity representing a Gate in an airport.
 * Gates are assigned to specific airports and can be used for flights.
 */
@Entity
@Table(name = "gates")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Gate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Gate number is required")
    @Column(nullable = false)
    private String gateNumber;

    @NotBlank(message = "Terminal is required")
    @Column(nullable = false)
    private String terminal;

    @NotNull(message = "Airport is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "airport_id", nullable = false)
    @JsonBackReference(value = "airport-gates")
    private Airport airport;
}
