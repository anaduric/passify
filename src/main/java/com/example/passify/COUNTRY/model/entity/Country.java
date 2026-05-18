package com.example.passify.COUNTRY.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false, unique = true)
    private String name;

    @Column(length = 3, nullable = false, unique = true)
    private String isoCode;

    @Column(length = 100, nullable = false)
    private String capital;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Continent continent;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Language language;

    @Column(columnDefinition = "TEXT")
    private String flagUrl;

    @Column(nullable = false)
    private Long population;
}