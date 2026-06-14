package com.example.passify.travel_alert.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.InvalidDateRangeException;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.travel_alert.mapper.TravelAlertMapper;
import com.example.passify.travel_alert.model.dto.TravelAlertRequest;
import com.example.passify.travel_alert.model.dto.TravelAlertResponse;
import com.example.passify.travel_alert.model.entity.AlertType;
import com.example.passify.travel_alert.model.entity.Severity;
import com.example.passify.travel_alert.model.entity.TravelAlert;
import com.example.passify.travel_alert.repository.TravelAlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TravelAlertService {

    @Autowired
    private TravelAlertRepository repository;

    @Autowired
    private TravelAlertMapper mapper;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ActivityLogService activityLogService;

    public List<TravelAlertResponse> getAllAlerts() {
        return mapper.toResponseList(repository.findAll());
    }

    public TravelAlertResponse getAlertById(Long id) {
        TravelAlert alert = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(alert);
    }

    public List<TravelAlertResponse> getAlertsByCountry(Long countryId) {
        return mapper.toResponseList(repository.findByCountryId(countryId));
    }

    public List<TravelAlertResponse> getActiveAlerts() {
        return mapper.toResponseList(repository.findByIsActive(true));
    }

    public List<TravelAlertResponse> getAlertsBySeverity(Severity severity) {
        return mapper.toResponseList(repository.findBySeverity(severity));
    }

    public List<TravelAlertResponse> getAlertsByType(AlertType alertType) {
        return mapper.toResponseList(repository.findByAlertType(alertType));
    }

    public TravelAlertResponse createAlert(TravelAlertRequest request) {
        if (request.getValidFrom().isAfter(request.getValidUntil())) {
            throw new InvalidDateRangeException();
        }

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        TravelAlert alert = mapper.toEntity(request);
        alert.setCountry(country);

        TravelAlert saved = repository.save(alert);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.CREATED, "Travel Alert", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public TravelAlertResponse updateAlert(Long id, TravelAlertRequest request) {
        TravelAlert alert = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (request.getValidFrom().isAfter(request.getValidUntil())) {
            throw new InvalidDateRangeException();
        }

        alert.setSeverity(request.getSeverity());
        alert.setAlertType(request.getAlertType());
        alert.setTitle(request.getTitle());
        alert.setDescription(request.getDescription());
        alert.setIsActive(request.getIsActive());
        alert.setValidFrom(request.getValidFrom());
        alert.setValidUntil(request.getValidUntil());

        TravelAlert saved = repository.save(alert);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.UPDATED, "Travel Alert", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public void deleteAlert(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);
        repository.deleteById(id);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.DELETED, "Travel Alert", String.valueOf(id));
    }

    public void deactivateExpiredAlerts() {
        List<TravelAlert> expired = repository.findByIsActiveAndValidUntilBefore(true, LocalDate.now());
        expired.forEach(alert -> alert.setIsActive(false));
        repository.saveAll(expired);
        System.out.println(expired.size() + " abgelaufene Alerts deaktiviert.");
    }

    private boolean isSecurityContextPresent() {
        return SecurityContextHolder.getContext().getAuthentication() != null;
    }
}