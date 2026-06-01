package com.example.passify.trip_entry.model.dto;

import com.example.passify.trip_entry.model.entity.Purpose;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TripEntryResponse {
    private Long id;
    private Long tripId;
    private Long countryId;
    private LocalDate arrival;
    private LocalDate departure;
    private Purpose purpose;
    private BigDecimal actualCost;
    private List<String> notes;
}