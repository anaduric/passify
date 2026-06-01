package com.example.passify.visa_requirement.service;

import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.DuplicateVisaRequirementException;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.exception.SameCountryException;
import com.example.passify.visa_requirement.mapper.VisaRequirementMapper;
import com.example.passify.visa_requirement.model.dto.VisaRequirementRequest;
import com.example.passify.visa_requirement.model.dto.VisaRequirementResponse;
import com.example.passify.visa_requirement.model.entity.VisaRequirement;
import com.example.passify.visa_requirement.model.entity.VisaType;
import com.example.passify.visa_requirement.repository.VisaRequirementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisaRequirementService {

    @Autowired
    private VisaRequirementRepository repository;

    @Autowired
    private VisaRequirementMapper mapper;

    @Autowired
    private CountryRepository countryRepository;

    public List<VisaRequirementResponse> getAllRequirements() {
        return mapper.toResponseList(repository.findAll());
    }

    public VisaRequirementResponse getById(Long id) {
        VisaRequirement requirement = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(requirement);
    }

    public List<VisaRequirementResponse> getByFromCountry(Long fromCountryId) {
        return mapper.toResponseList(repository.findByFromCountryId(fromCountryId));
    }

    public List<VisaRequirementResponse> getByToCountry(Long toCountryId) {
        return mapper.toResponseList(repository.findByToCountryId(toCountryId));
    }

    public List<VisaRequirementResponse> getByVisaType(VisaType visaType) {
        return mapper.toResponseList(repository.findByVisaType(visaType));
    }

    public VisaRequirementResponse getByFromAndToCountry(Long fromCountryId, Long toCountryId) {
        VisaRequirement requirement = repository.findByFromCountryIdAndToCountryId(fromCountryId, toCountryId)
                .orElseThrow(() -> new ResourceNotFoundException(fromCountryId));
        return mapper.toResponse(requirement);
    }

    public VisaRequirementResponse createRequirement(VisaRequirementRequest request) {
        if (request.getFromCountryId().equals(request.getToCountryId())) {
            throw new SameCountryException();
        }

        if (repository.existsByFromCountryIdAndToCountryId(
                request.getFromCountryId(), request.getToCountryId())) {
            throw new DuplicateVisaRequirementException(
                    request.getFromCountryId(), request.getToCountryId());
        }

        Country fromCountry = countryRepository.findById(request.getFromCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getFromCountryId()));

        Country toCountry = countryRepository.findById(request.getToCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getToCountryId()));

        VisaRequirement requirement = mapper.toEntity(request);
        requirement.setFromCountry(fromCountry);
        requirement.setToCountry(toCountry);

        return mapper.toResponse(repository.save(requirement));
    }

    public VisaRequirementResponse updateRequirement(Long id, VisaRequirementRequest request) {
        VisaRequirement requirement = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (request.getFromCountryId().equals(request.getToCountryId())) {
            throw new SameCountryException();
        }

        requirement.setVisaType(request.getVisaType());
        requirement.setMaxStayDays(request.getMaxStayDays());
        requirement.setFee(request.getFee());
        requirement.setProcessingDays(request.getProcessingDays());
        requirement.setNotes(request.getNotes());

        return mapper.toResponse(repository.save(requirement));
    }

    public void deleteRequirement(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);
        repository.deleteById(id);
    }
}