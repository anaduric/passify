package com.example.passify.user_profile.model.dto;

import com.example.passify.country.model.entity.Currency;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileResponse {
    private Long id;
    private Long userId;
    private String bio;
    private String profilePictureUrl;
    private Currency preferredCurrency;
    private Boolean emailAlertsEnabled;
}