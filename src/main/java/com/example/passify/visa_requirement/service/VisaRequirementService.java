package com.example.passify.visa_requirement.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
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
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class VisaRequirementService {

    @Autowired
    private VisaRequirementRepository repository;

    @Autowired
    private VisaRequirementMapper mapper;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ActivityLogService activityLogService;

    public List<VisaRequirementResponse> getAllRequirements(Pageable pageable) {
        return mapper.toResponseList(repository.findAll(pageable).getContent());
    }

    public VisaRequirementResponse getById(Long id) {
        VisaRequirement requirement = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(requirement);
    }

    public List<VisaRequirementResponse> getByFromCountry(Long fromCountryId, Pageable pageable) {
        return mapper.toResponseList(repository.findByFromCountryId(fromCountryId, pageable).getContent());
    }

    public List<VisaRequirementResponse> getByToCountry(Long toCountryId, Pageable pageable) {
        return mapper.toResponseList(repository.findByToCountryId(toCountryId, pageable).getContent());
    }

    public List<VisaRequirementResponse> getByVisaType(VisaType visaType, Pageable pageable) {
        return mapper.toResponseList(repository.findByVisaType(visaType, pageable).getContent());
    }

    public List<VisaRequirementResponse> getByFromCountryAndVisaType(Long fromCountryId, VisaType visaType, Pageable pageable) {
        return mapper.toResponseList(repository.findByFromCountryIdAndVisaType(fromCountryId, visaType, pageable).getContent());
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

        VisaRequirement saved = repository.save(requirement);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.CREATED, "Visa Requirement", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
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

        VisaRequirement saved = repository.save(requirement);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.UPDATED, "Visa Requirement", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public void deleteRequirement(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);
        repository.deleteById(id);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.DELETED, "Visa Requirement", String.valueOf(id));
    }

    public List<Map<String, Object>> getPassportPowerRanking() {
        return repository.findPassportPowerRanking();
    }

    private boolean isSecurityContextPresent() {
        return SecurityContextHolder.getContext().getAuthentication() != null;
    }
}