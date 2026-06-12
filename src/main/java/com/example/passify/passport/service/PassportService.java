package com.example.passify.passport.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
import com.example.passify.country.model.entity.Country;
import com.example.passify.country.repository.CountryRepository;
import com.example.passify.exception.ResourceNotFoundException;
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
        if (!securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(userId)) {
            throw new ResourceNotFoundException(userId);
        }
        return mapper.toResponseList(repository.findByUserId(userId));
    }

    public PassportResponse getPassportById(Long id) {
        Passport passport = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!securityUtils.isAdmin() &&
                !passport.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new ResourceNotFoundException(id);
        }
        return mapper.toResponse(passport);
    }

    public List<PassportResponse> getExpiredPassports() {
        return mapper.toResponseList(repository.findByExpiryDateBefore(LocalDate.now()));
    }

    public PassportResponse createPassport(PassportRequest request) {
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

    public PassportResponse updatePassport(Long id, PassportRequest request) {
        Passport passport = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!securityUtils.isAdmin() &&
                !passport.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new ResourceNotFoundException(id);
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

    public void deletePassport(Long id) {
        Passport passport = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        if (!securityUtils.isAdmin() &&
                !passport.getUser().getId().equals(securityUtils.getCurrentUserId())) {
            throw new ResourceNotFoundException(id);
        }
        repository.deleteById(id);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.DELETED, "Passport", String.valueOf(id));
    }
}