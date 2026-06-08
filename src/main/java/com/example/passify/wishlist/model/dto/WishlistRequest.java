package com.example.passify.wishlist.model.dto;

import com.example.passify.wishlist.model.entity.Priority;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WishlistRequest {

    @NotNull(message = "User ID darf nicht null sein!")
    private Long userId;

    @NotNull(message = "Country ID darf nicht null sein!")
    private Long countryId;

    @NotNull(message = "Priorität muss angegeben werden!")
    private Priority priority;

    @Min(value = 2025, message = "Ziel-Jahr muss 2025 oder später sein!")
    private Integer targetYear;

    @Size(max = 500, message = "Notiz darf maximal 500 Zeichen lang sein!")
    private String notes;
}