package com.example.passify.visa_application.model.dto;

import com.example.passify.visa_application.model.entity.ApplicationStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VisaApplicationRequest {

    @NotNull(message = "User ID darf nicht null sein!")
    private Long userId;

    @NotNull(message = "Passport ID darf nicht null sein!")
    private Long passportId;

    @NotNull(message = "Country ID darf nicht null sein!")
    private Long countryId;

    @NotNull(message = "Status muss angegeben werden!")
    private ApplicationStatus status;

    @NotNull(message = "Antragsdatum muss angegeben werden!")
    private LocalDate applicationDate;

    private LocalDate approvalDate;

    private LocalDate expiryDate;
}