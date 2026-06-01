package com.example.passify.country.model.dto;

import com.example.passify.country.model.entity.Continent;
import com.example.passify.country.model.entity.Currency;
import com.example.passify.country.model.entity.Language;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryResponse {
    private Long id;
    private String name;
    private String isoCode;
    private String capital;
    private Continent continent;
    private Currency currency;
    private Language language;
    private String flagUrl;
    private Long population;
}