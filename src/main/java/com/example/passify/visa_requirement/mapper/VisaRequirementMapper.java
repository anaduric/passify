package com.example.passify.visa_requirement.mapper;

import com.example.passify.visa_requirement.model.dto.VisaRequirementRequest;
import com.example.passify.visa_requirement.model.dto.VisaRequirementResponse;
import com.example.passify.visa_requirement.model.entity.VisaRequirement;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VisaRequirementMapper {

    @Mapping(source = "fromCountry.id", target = "fromCountryId")
    @Mapping(source = "fromCountry.name", target = "fromCountryName")
    @Mapping(source = "toCountry.id", target = "toCountryId")
    @Mapping(source = "toCountry.name", target = "toCountryName")
    VisaRequirementResponse toResponse(VisaRequirement visaRequirement);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fromCountry", ignore = true)
    @Mapping(target = "toCountry", ignore = true)
    VisaRequirement toEntity(VisaRequirementRequest request);

    List<VisaRequirementResponse> toResponseList(List<VisaRequirement> requirements);
}