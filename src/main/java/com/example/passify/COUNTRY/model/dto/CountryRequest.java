package com.example.passify.COUNTRY.model.dto;

import com.example.passify.COUNTRY.model.entity.Continent;
import com.example.passify.COUNTRY.model.entity.Currency;
import com.example.passify.COUNTRY.model.entity.Language;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryRequest {
    @NotBlank(message = "Name darf nicht leer sein!")
    @Size(min = 2, max = 100, message = "Name muss zwischen 2 und 100 Zeichen lang sein!")
    private String name;

    @NotBlank(message = "ISO-Code darf nicht leer sein!")
    @Size(min = 2, max = 3, message = "ISO-Code muss 2 oder 3 Zeichen lang sein!")
    private String isoCode;

    @NotBlank(message = "Hauptstadt darf nicht leer sein!")
    private String capital;

    @NotNull(message = "Kontinent muss angegeben werden!")
    private Continent continent;

    @NotNull(message = "Währung muss angegeben werden!")
    private Currency currency;

    @NotNull(message = "Sprache muss angegeben werden!")
    private Language language;

    @NotBlank(message = "Flaggen-URL darf nicht leer sein!")
    private String flagUrl;

    @NotNull(message = "Einwohnerzahl muss angegeben werden!")
    @Min(value = 0, message = "Einwohnerzahl darf nicht negativ sein!")
    private Long population;
}