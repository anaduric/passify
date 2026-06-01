package com.example.passify.user_profile.controller;

import com.example.passify.user_profile.model.dto.UserProfileRequest;
import com.example.passify.user_profile.model.dto.UserProfileResponse;
import com.example.passify.user_profile.service.UserProfileService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/{userId}/profile")
public class UserProfileController {

    @Autowired
    private UserProfileService userProfileService;

    @GetMapping
    public ResponseEntity<UserProfileResponse> getProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(userProfileService.getByUserId(userId));
    }

    @PostMapping
    public ResponseEntity<UserProfileResponse> createProfile(@PathVariable Long userId,
                                                             @Valid @RequestBody UserProfileRequest request) {
        request.setUserId(userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(userProfileService.createProfile(request));
    }

    @PutMapping
    public ResponseEntity<UserProfileResponse> updateProfile(@PathVariable Long userId,
                                                             @Valid @RequestBody UserProfileRequest request) {
        return ResponseEntity.ok(userProfileService.updateProfile(userId, request));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteProfile(@PathVariable Long userId) {
        userProfileService.deleteProfile(userId);
        return ResponseEntity.noContent().build();
    }
}