package com.example.passify.passport.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.exception.UnauthorizedAccessException;
import com.example.passify.passport.mapper.PassportMapper;
import com.example.passify.passport.model.dto.PassportRequest;
import com.example.passify.passport.model.dto.PassportResponse;
import com.example.passify.passport.model.entity.Passport;
import com.example.passify.passport.repository.PassportRepository;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PassportService {

    @Autowired
    private PassportRepository repository;

    @Autowired
    private PassportMapper mapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ActivityLogService activityLogService;

    public List<PassportResponse> getPassportsByUser(Long userId) {
        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(userId)) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du bist nicht berechtigt, die Pässe des Users mit der ID " + userId + " einzusehen!");
        }

        return mapper.toResponseList(repository.findByUserId(userId));
    }

    public PassportResponse getPassportById(Long userId, Long id) {
        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(userId)) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du hast keine Berechtigung, auf den Pfad von User " + userId + " zuzugreifen!");
        }

        Passport passport = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!passport.getUser().getId().equals(userId)) {
            throw new UnauthorizedAccessException("Pfad-Konflikt: Der Pass mit der ID " + id + " gehört nicht zum User-Pfad /users/" + userId);
        }

        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !passport.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du hast keine Berechtigung für diesen Pass!");
        }

        return mapper.toResponse(passport);
    }

    public List<PassportResponse> getExpiredPassports() {
        return mapper.toResponseList(repository.findByExpiryDateBefore(LocalDate.now()));
    }

    public PassportResponse createPassport(Long userId, PassportRequest request) {
        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !userId.equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst keine Pässe für andere User erstellen!");
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getUserId()));

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        Passport passport = mapper.toEntity(request);
        passport.setUser(user);
        passport.setCountry(country);

        Passport saved = repository.save(passport);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.CREATED, "Passport", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public PassportResponse updatePassport(Long userId, Long id, PassportRequest request) {
        Passport passport = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!securityUtils.isAdmin() && !passport.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst diesen Pass nicht bearbeiten!");
        }

        if (!passport.getUser().getId().equals(userId)) {
            throw new UnauthorizedAccessException("Pfad-Konflikt: Der zu bearbeitende Pass gehört nicht zum User mit der ID " + userId);
        }

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getCountryId()));

        passport.setCountry(country);
        passport.setPassportNumber(request.getPassportNumber());
        passport.setExpiryDate(request.getExpiryDate());
        passport.setIsMain(request.getIsMain());

        Passport saved = repository.save(passport);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.UPDATED, "Passport", String.valueOf(saved.getId()));

        return mapper.toResponse(saved);
    }

    public void deletePassport(Long userId, Long id) {
        Passport passport = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!securityUtils.isAdmin() && !passport.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst diesen Pass nicht löschen!");
        }

        if (!passport.getUser().getId().equals(userId)) {
            throw new UnauthorizedAccessException("Pfad-Konflikt: Der zu löschende Pass gehört nicht zum User mit der ID " + userId);
        }

        repository.deleteById(id);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.DELETED, "Passport", String.valueOf(id));
    }
}