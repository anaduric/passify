package com.example.passify.user_profile.service;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.service.ActivityLogService;
import com.example.passify.config.SecurityUtils;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.exception.UnauthorizedAccessException;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
import com.example.passify.user_profile.mapper.UserProfileMapper;
import com.example.passify.user_profile.model.dto.UserProfileRequest;
import com.example.passify.user_profile.model.dto.UserProfileResponse;
import com.example.passify.user_profile.model.entity.UserProfile;
import com.example.passify.user_profile.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserProfileService {

    @Autowired
    private UserProfileRepository repository;

    @Autowired
    private UserProfileMapper mapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ActivityLogService activityLogService;

    public UserProfileResponse getByUserId(Long userId) {
        UserProfile profile = repository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(userId));
        return mapper.toResponse(profile);
    }

    public UserProfileResponse createProfile(UserProfileRequest request) {
        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !request.getUserId().equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst kein Profil für einen anderen User erstellen!");
        }

        if (repository.findByUserId(request.getUserId()).isPresent()) {
            throw new IllegalStateException("Datenkonflikt: Dieser User besitzt bereits ein Profil! Nutze PUT zum Aktualisieren.");
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getUserId()));

        UserProfile profile = mapper.toEntity(request);
        profile.setUser(user);
        profile.setEmailAlertsEnabled(
                request.getEmailAlertsEnabled() != null ? request.getEmailAlertsEnabled() : false
        );

        UserProfile saved = repository.save(profile);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.CREATED, "UserProfiles", String.valueOf(saved.getUser().getId()));

        return mapper.toResponse(saved);
    }

    public UserProfileResponse updateProfile(Long userId, UserProfileRequest request) {
        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !userId.equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst nur dein eigenes Profil bearbeiten!");
        }

        UserProfile profile = repository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(userId));

        profile.setBio(request.getBio());
        profile.setProfilePictureUrl(request.getProfilePictureUrl());
        profile.setPreferredCurrency(request.getPreferredCurrency());
        if (request.getEmailAlertsEnabled() != null) {
            profile.setEmailAlertsEnabled(request.getEmailAlertsEnabled());
        }

        UserProfile saved = repository.save(profile);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.UPDATED, "UserProfiles", String.valueOf(userId));

        return mapper.toResponse(saved);
    }

    public void deleteProfile(Long userId) {
        if (securityUtils.getCurrentUserId() != null && !securityUtils.isAdmin() && !userId.equals(securityUtils.getCurrentUserId())) {
            throw new UnauthorizedAccessException("Sicherheitsverletzung: Du darfst das Profil eines anderen Users nicht löschen!");
        }

        UserProfile profile = repository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(userId));

        repository.delete(profile);

        activityLogService.log(securityUtils.getCurrentUserId(), Action.DELETED, "UserProfiles", String.valueOf(userId));
    }
}