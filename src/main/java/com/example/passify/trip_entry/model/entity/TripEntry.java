package com.example.passify.trip_entry.model.entity;

import com.example.passify.country.model.entity.Country;
import com.example.passify.trip.model.entity.Trip;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TripEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    @ManyToOne
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    @Column(nullable = false)
    private LocalDate arrival;

    @Column(nullable = false)
    private LocalDate departure;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Purpose purpose;

    @Column(nullable = false)
    private BigDecimal actualCost;

    @ElementCollection
    @CollectionTable(name = "trip_entry_notes", joinColumns = @JoinColumn(name = "trip_entry_id"))
    @Column(name = "note")
    private List<String> notes;
}