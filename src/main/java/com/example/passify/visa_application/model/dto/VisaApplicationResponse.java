package com.example.passify.visa_application.model.dto;

import com.example.passify.visa_application.model.entity.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VisaApplicationResponse {
    private Long id;
    private Long userId;
    private String userFirstName;
    private String userLastName;
    private Long passportId;
    private String passportNumber;
    private Long countryId;
    private String countryName;
    private ApplicationStatus status;
    private LocalDate applicationDate;
    private LocalDate approvalDate;
    private LocalDate expiryDate;
}