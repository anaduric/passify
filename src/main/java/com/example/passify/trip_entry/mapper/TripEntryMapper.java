package com.example.passify.trip_entry.mapper;

import com.example.passify.trip_entry.model.dto.TripEntryRequest;
import com.example.passify.trip_entry.model.dto.TripEntryResponse;
import com.example.passify.trip_entry.model.entity.TripEntry;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TripEntryMapper {

    @Mapping(source = "trip.id", target = "tripId")
    @Mapping(source = "country.id", target = "countryId")
    TripEntryResponse toResponse(TripEntry tripEntry);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "trip", ignore = true)
    @Mapping(target = "country", ignore = true)
    TripEntry toEntity(TripEntryRequest request);

    List<TripEntryResponse> toResponseList(List<TripEntry> entries);
}