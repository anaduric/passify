package com.example.passify.trip_entry.model.dto;

import com.example.passify.trip_entry.model.entity.Purpose;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TripEntryRequest {

    @NotNull(message = "Trip ID darf nicht null sein!")
    private Long tripId;

    @NotNull(message = "Country ID darf nicht null sein!")
    private Long countryId;

    @NotNull(message = "Ankunftsdatum muss angegeben werden!")
    private LocalDate arrival;

    @NotNull(message = "Abreisedatum muss angegeben werden!")
    private LocalDate departure;

    @NotNull(message = "Zweck muss angegeben werden!")
    private Purpose purpose;

    @NotNull(message = "Kosten müssen angegeben werden!")
    @Min(value = 0, message = "Kosten dürfen nicht negativ sein!")
    private BigDecimal actualCost;

    private List<String> notes;
}