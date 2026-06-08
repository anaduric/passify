package com.example.passify.airline.model.entity;

import com.example.passify.country.model.entity.Country;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Airline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(length = 2, nullable = false, unique = true)
    private String iataCode;

    @Column(nullable = false)
    private Boolean isActive;
}