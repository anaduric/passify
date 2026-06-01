package com.example.passify.user_profile.service;

import com.example.passify.exception.ResourceNotFoundException;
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

    public UserProfileResponse getByUserId(Long userId) {
        UserProfile profile = repository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(userId));
        return mapper.toResponse(profile);
    }

    public UserProfileResponse createProfile(UserProfileRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(request.getUserId()));

        UserProfile profile = mapper.toEntity(request);
        profile.setUser(user);
        profile.setEmailAlertsEnabled(
                request.getEmailAlertsEnabled() != null ? request.getEmailAlertsEnabled() : false
        );

        return mapper.toResponse(repository.save(profile));
    }

    public UserProfileResponse updateProfile(Long userId, UserProfileRequest request) {
        UserProfile profile = repository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(userId));

        profile.setBio(request.getBio());
        profile.setProfilePictureUrl(request.getProfilePictureUrl());
        profile.setPreferredCurrency(request.getPreferredCurrency());
        if (request.getEmailAlertsEnabled() != null) {
            profile.setEmailAlertsEnabled(request.getEmailAlertsEnabled());
        }

        return mapper.toResponse(repository.save(profile));
    }

    public void deleteProfile(Long userId) {
        UserProfile profile = repository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(userId));
        repository.delete(profile);
    }
}