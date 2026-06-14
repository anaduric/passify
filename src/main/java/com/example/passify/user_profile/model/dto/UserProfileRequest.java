package com.example.passify.user_profile.model.dto;

import com.example.passify.country.model.entity.Currency;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileRequest {

    @NotNull(message = "User ID darf nicht null sein!")
    private Long userId;

    @Size(max = 500, message = "Bio darf maximal 500 Zeichen lang sein!")
    private String bio;

    private String profilePictureUrl;

    @NotNull(message = "Bitte gib eine bevorzugte Währung an!")
    private Currency preferredCurrency;

    private Boolean emailAlertsEnabled;
}