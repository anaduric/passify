package com.example.passify.COUNTRY.mapper;

import com.example.passify.COUNTRY.model.dto.CountryRequest;
import com.example.passify.COUNTRY.model.dto.CountryResponse;
import com.example.passify.COUNTRY.model.entity.Country;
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
