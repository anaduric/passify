package com.example.passify.country.mapper;

import com.example.passify.country.model.dto.CountryRequest;
import com.example.passify.country.model.dto.CountryResponse;
import com.example.passify.country.model.entity.Country;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CountryMapper {
    CountryResponse toResponse(Country country);

    @Mapping(target = "id", ignore = true)
    Country toEntity(CountryRequest countryRequest);

    List<CountryResponse> toResponseList(List<Country> countries);
}
