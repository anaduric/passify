package com.example.passify.trip.model.dto;

import com.example.passify.country.model.entity.Currency;
import com.example.passify.trip.model.entity.Status;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TripRequest {

    @NotNull(message = "User ID darf nicht null sein!")
    private Long userId;

    @NotBlank(message = "Titel darf nicht leer sein!")
    @Size(min = 2, max = 150, message = "Titel muss zwischen 2 und 150 Zeichen lang sein!")
    private String title;

    @Size(max = 1000, message = "Beschreibung darf maximal 1000 Zeichen lang sein!")
    private String description;

    @NotNull(message = "Startdatum muss angegeben werden!")
    private LocalDate startDate;

    @NotNull(message = "Enddatum muss angegeben werden!")
    private LocalDate endDate;

    @NotNull(message = "Status muss angegeben werden!")
    private Status status;

    @NotNull(message = "Budget muss angegeben werden!")
    @Min(value = 0, message = "Budget darf nicht negativ sein!")
    private BigDecimal budget;

    @NotNull(message = "Währung muss angegeben werden!")
    private Currency currency;
}