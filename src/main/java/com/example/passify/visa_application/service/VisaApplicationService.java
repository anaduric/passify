package com.example.passify.visa_application.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.PassportNotBelongToUserException;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.exception.UnauthorizedAccessException;
import com.example.passify.exception.VisaNotRequiredException;
import com.example.passify.passport.model.entity.Passport;
import com.example.passify.passport.repository.PassportRepository;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
import com.example.passify.visa_application.mapper.VisaApplicationMapper;
import com.example.passify.visa_application.model.dto.VisaApplicationRequest;
import com.example.passify.visa_application.model.dto.VisaApplicationResponse;
import com.example.passify.visa_application.model.entity.ApplicationStatus;
import com.example.passify.visa_application.model.entity.VisaApplication;
import com.example.passify.visa_application.repository.VisaApplicationRepository;
import com.example.passify.visa_requirement.model.entity.VisaType;
import com.example.passify.visa_requirement.repository.VisaRequirementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class VisaApplicationService {

    @Autowired
    private VisaApplicationRepository repository;

    @Autowired
    private VisaApplicationMapper mapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PassportRepository passportRepository;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private VisaRequirementRepository visaRequirementRepository;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ActivityLogService activityLogService;

    public List<VisaApplicationResponse> getAllApplications() {
        if (!isSecurityContextPresent()) {
            return mapper.toResponseList(repository.findAll());
        }

        if (securityUtils.isAdmin()) {
            return mapper.toResponseList(repository.findAll());
        }
        return mapper.toResponseList(
                repository.findByUserId(securityUtils.getCurrentUserId())
        );
    }

    public VisaApplicationResponse getApplicationById(Long id) {
        VisaApplication application = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (isSecurityContextPresent() && !securityUtils.isAdmin() &&
                !application.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new ResourceNotFoundException(id);
        }
        return mapper.toResponse(application);
    }

    public List<VisaApplicationResponse> getApplicationsByUser(Long userId) {
        if (isSecurityContextPresent() && !securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(userId)) {
            throw new ResourceNotFoundException(userId);
        }
        return mapper.toResponseList(repository.findByUserId(userId));
    }

    public List<VisaApplicationResponse> getApplicationsByStatus(ApplicationStatus status) {
        if (isSecurityContextPresent() && !securityUtils.isAdmin()) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Nur Administratoren dürfen globale Status-Listen einsehen!");
        }
        return mapper.toResponseList(repository.findByStatus(status));
    }

    public List<VisaApplicationResponse> getApplicationsByUserAndStatus(Long userId, ApplicationStatus status) {
        if (isSecurityContextPresent() && !securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(userId)) {
            throw new ResourceNotFoundException(userId);
        }
        return mapper.toResponseList(repository.findByUserIdAndStatus(userId, status));
    }

    public VisaApplicationResponse createApplication(VisaApplicationRequest request) {
        if (isSecurityContextPresent()) {
            if (securityUtils.getCurrentUserId() != null &&
                    !securityUtils.isAdmin() &&
                    !request.getUserId().equals(securityUtils.getCurrentUserId())) {
                throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst keine Anträge für andere Personen einreichen!");
            }
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getUserId()));

        Passport passport = passportRepository.findById(request.getPassportId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getPassportId()));

        if (!passport.getUser().getId().equals(request.getUserId())) {
            throw new PassportNotBelongToUserException(request.getPassportId(), request.getUserId());
        }

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        visaRequirementRepository
                .findByFromCountryIdAndToCountryId(passport.getCountry().getId(), request.getCountryId())
                .ifPresent(requirement -> {
                    if (requirement.getVisaType() == VisaType.VISA_FREE) {
                        throw new VisaNotRequiredException(
                                passport.getCountry().getId(), request.getCountryId());
                    }
                });

        VisaApplication application = mapper.toEntity(request);
        application.setUser(user);
        application.setPassport(passport);
        application.setCountry(country);

        if (isSecurityContextPresent() && !securityUtils.isAdmin()) {
            application.setStatus(ApplicationStatus.PENDING);
        } else {
            application.setStatus(request.getStatus());
        }

        VisaApplication saved = repository.save(application);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.CREATED, "Visa Application", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public VisaApplicationResponse updateStatus(Long id, ApplicationStatus status,
                                                LocalDate approvalDate, LocalDate expiryDate) {
        VisaApplication application = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (isSecurityContextPresent() && !securityUtils.isAdmin()) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Nur Administratoren dürfen den Status von Visa-Anträgen ändern!");
        }

        application.setStatus(status);
        application.setApprovalDate(approvalDate);
        application.setExpiryDate(expiryDate);

        VisaApplication saved = repository.save(application);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.UPDATED, "Visa Application", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public void deleteApplication(Long id) {
        VisaApplication application = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (isSecurityContextPresent() && !securityUtils.isAdmin() &&
                !application.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new ResourceNotFoundException(id);
        }
        repository.deleteById(id);

        Long currentUserId = isSecurityContextPresent() ? securityUtils.getCurrentUserId() : null;
        activityLogService.log(currentUserId, Action.DELETED, "Visa Application", String.valueOf(id));
    }

    public void expireOldApplications() {
        List<VisaApplication> expired = repository.findByStatusAndExpiryDateBefore(
                ApplicationStatus.APPROVED, LocalDate.now());
        expired.forEach(a -> a.setStatus(ApplicationStatus.EXPIRED));
        repository.saveAll(expired);
        System.out.println(expired.size() + " Visa-Anträge auf EXPIRED gesetzt.");
    }

    private boolean isSecurityContextPresent() {
        return SecurityContextHolder.getContext().getAuthentication() != null;
    }
}