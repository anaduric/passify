package com.example.passify.visa_application.mapper;

import com.example.passify.visa_application.model.dto.VisaApplicationRequest;
import com.example.passify.visa_application.model.dto.VisaApplicationResponse;
import com.example.passify.visa_application.model.entity.VisaApplication;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VisaApplicationMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "user.firstName", target = "userFirstName")
    @Mapping(source = "user.lastName", target = "userLastName")
    @Mapping(source = "passport.id", target = "passportId")
    @Mapping(source = "passport.passportNumber", target = "passportNumber")
    @Mapping(source = "country.id", target = "countryId")
    @Mapping(source = "country.name", target = "countryName")
    VisaApplicationResponse toResponse(VisaApplication visaApplication);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "passport", ignore = true)
    @Mapping(target = "country", ignore = true)
    VisaApplication toEntity(VisaApplicationRequest request);

    List<VisaApplicationResponse> toResponseList(List<VisaApplication> applications);
}