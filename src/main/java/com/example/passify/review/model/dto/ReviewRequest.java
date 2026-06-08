package com.example.passify.review.model.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewRequest {

    @NotNull(message = "User ID darf nicht null sein!")
    private Long userId;

    @NotNull(message = "Country ID darf nicht null sein!")
    private Long countryId;

    @NotNull(message = "Bewertung muss angegeben werden!")
    @Min(value = 1, message = "Bewertung muss mindestens 1 sein!")
    @Max(value = 5, message = "Bewertung darf maximal 5 sein!")
    private Integer rating;

    @NotBlank(message = "Titel darf nicht leer sein!")
    @Size(min = 3, max = 150, message = "Titel muss zwischen 3 und 150 Zeichen lang sein!")
    private String title;

    @NotBlank(message = "Inhalt darf nicht leer sein!")
    @Size(min = 10, message = "Inhalt muss mindestens 10 Zeichen lang sein!")
    private String content;

    @NotNull(message = "Besuchsdatum muss angegeben werden!")
    @PastOrPresent(message = "Besuchsdatum darf nicht in der Zukunft liegen!")
    private LocalDate visitedAt;
}