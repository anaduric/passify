package com.example.passify.passport.model.dto;

import jakarta.validation.constraints.Future;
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
public class PassportRequest {

    @NotNull(message = "User ID darf nicht null sein!")
    private Long userId;

    @NotNull(message = "Country ID darf nicht null sein!")
    private Long countryId;

    @NotBlank(message = "Passnummer darf nicht leer sein!")
    @Size(min = 5, max = 20, message = "Passnummer muss zwischen 5 und 20 Zeichen lang sein!")
    private String passportNumber;

    @NotNull(message = "Ablaufdatum muss angegeben werden!")
    @Future(message = "Ablaufdatum muss in der Zukunft liegen!")
    private LocalDate expiryDate;

    @NotNull(message = "isMain muss angegeben werden!")
    private Boolean isMain;
}