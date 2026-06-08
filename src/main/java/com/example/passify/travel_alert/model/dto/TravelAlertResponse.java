package com.example.passify.travel_alert.model.dto;

import com.example.passify.travel_alert.model.entity.AlertType;
import com.example.passify.travel_alert.model.entity.Severity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TravelAlertResponse {
    private Long id;
    private Long countryId;
    private String countryName;
    private Severity severity;
    private AlertType alertType;
    private String title;
    private String description;
    private Boolean isActive;
    private LocalDate validFrom;
    private LocalDate validUntil;
}