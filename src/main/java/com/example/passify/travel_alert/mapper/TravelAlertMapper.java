package com.example.passify.travel_alert.mapper;

import com.example.passify.travel_alert.model.dto.TravelAlertRequest;
import com.example.passify.travel_alert.model.dto.TravelAlertResponse;
import com.example.passify.travel_alert.model.entity.TravelAlert;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TravelAlertMapper {

    @Mapping(source = "country.id", target = "countryId")
    @Mapping(source = "country.name", target = "countryName")
    TravelAlertResponse toResponse(TravelAlert travelAlert);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "country", ignore = true)
    TravelAlert toEntity(TravelAlertRequest request);

    List<TravelAlertResponse> toResponseList(List<TravelAlert> alerts);
}