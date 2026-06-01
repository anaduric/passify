package com.example.passify.visa_requirement.model.entity;

import com.example.passify.country.model.entity.Country;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VisaRequirement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "from_country_id", nullable = false)
    private Country fromCountry;

    @ManyToOne
    @JoinColumn(name = "to_country_id", nullable = false)
    private Country toCountry;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VisaType visaType;

    @Column(nullable = false)
    private Integer maxStayDays;

    @Column(nullable = false)
    private BigDecimal fee;

    @Column(nullable = false)
    private Integer processingDays;

    @ElementCollection
    @CollectionTable(name = "visa_requirement_notes", joinColumns = @JoinColumn(name = "visa_requirement_id"))
    @Column(name = "note")
    private List<String> notes;
}