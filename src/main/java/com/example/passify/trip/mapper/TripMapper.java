package com.example.passify.trip.mapper;

import com.example.passify.trip.model.dto.TripRequest;
import com.example.passify.trip.model.dto.TripResponse;
import com.example.passify.trip.model.entity.Trip;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TripMapper {

    @Mapping(source = "user.id", target = "userId")
    TripResponse toResponse(Trip trip);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    Trip toEntity(TripRequest request);

    List<TripResponse> toResponseList(List<Trip> trips);
}