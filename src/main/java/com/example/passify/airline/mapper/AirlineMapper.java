package com.example.passify.airline.mapper;

import com.example.passify.airline.model.dto.AirlineRequest;
import com.example.passify.airline.model.dto.AirlineResponse;
import com.example.passify.airline.model.entity.Airline;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AirlineMapper {

    @Mapping(source = "country.id", target = "countryId")
    @Mapping(source = "country.name", target = "countryName")
    AirlineResponse toResponse(Airline airline);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "country", ignore = true)
    Airline toEntity(AirlineRequest request);

    List<AirlineResponse> toResponseList(List<Airline> airlines);
}