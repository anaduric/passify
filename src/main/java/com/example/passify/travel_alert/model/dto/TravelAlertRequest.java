package com.example.passify.travel_alert.model.dto;

import com.example.passify.travel_alert.model.entity.AlertType;
import com.example.passify.travel_alert.model.entity.Severity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TravelAlertRequest {

    @NotNull(message = "Country ID darf nicht null sein!")
    private Long countryId;

    @NotNull(message = "Schweregrad muss angegeben werden!")
    private Severity severity;

    @NotNull(message = "Alert-Typ muss angegeben werden!")
    private AlertType alertType;

    @NotBlank(message = "Titel darf nicht leer sein!")
    @Size(min = 5, max = 200, message = "Titel muss zwischen 5 und 200 Zeichen lang sein!")
    private String title;

    @NotBlank(message = "Beschreibung darf nicht leer sein!")
    private String description;

    @NotNull(message = "isActive muss angegeben werden!")
    private Boolean isActive;

    @NotNull(message = "Startdatum muss angegeben werden!")
    private LocalDate validFrom;

    @NotNull(message = "Enddatum muss angegeben werden!")
    private LocalDate validUntil;
}