package com.example.passify.passport.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PassportResponse {
    private Long id;
    private Long userId;
    private Long countryId;
    private String countryName;
    private String passportNumber;
    private LocalDate expiryDate;
    private Boolean isMain;
}