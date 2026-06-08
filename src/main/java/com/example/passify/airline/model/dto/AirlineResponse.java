package com.example.passify.airline.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AirlineResponse {
    private Long id;
    private Long countryId;
    private String countryName;
    private String name;
    private String iataCode;
    private Boolean isActive;
}