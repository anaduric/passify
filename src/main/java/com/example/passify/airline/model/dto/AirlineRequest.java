package com.example.passify.airline.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AirlineRequest {

    @NotNull(message = "Country ID darf nicht null sein!")
    private Long countryId;

    @NotBlank(message = "Name darf nicht leer sein!")
    @Size(min = 2, max = 100, message = "Name muss zwischen 2 und 100 Zeichen lang sein!")
    private String name;

    @NotBlank(message = "IATA-Code darf nicht leer sein!")
    @Size(min = 2, max = 2, message = "IATA-Code muss genau 2 Zeichen lang sein!")
    private String iataCode;

    @NotNull(message = "isActive muss angegeben werden!")
    private Boolean isActive;
}