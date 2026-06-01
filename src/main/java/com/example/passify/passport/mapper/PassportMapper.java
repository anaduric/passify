package com.example.passify.passport.mapper;

import com.example.passify.passport.model.dto.PassportRequest;
import com.example.passify.passport.model.dto.PassportResponse;
import com.example.passify.passport.model.entity.Passport;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PassportMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "country.id", target = "countryId")
    @Mapping(source = "country.name", target = "countryName")
    PassportResponse toResponse(Passport passport);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "country", ignore = true)
    Passport toEntity(PassportRequest request);

    List<PassportResponse> toResponseList(List<Passport> passports);
}