package com.example.passify.user.service;

import com.example.passify.activity_log.repository.ActivityLogRepository;
import com.example.passify.config.SecurityUtils;
import com.example.passify.exception.EntityInUseException;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.passport.repository.PassportRepository;
import com.example.passify.review.repository.ReviewRepository;
import com.example.passify.trip.repository.TripRepository;
import com.example.passify.user.mapper.UserMapper;
import com.example.passify.user.model.dto.UserRequest;
import com.example.passify.user.model.dto.UserResponse;
import com.example.passify.user.model.entity.Role;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
import com.example.passify.user_profile.repository.UserProfileRepository;
import com.example.passify.visa_application.repository.VisaApplicationRepository;
import com.example.passify.wishlist.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private UserMapper mapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private PassportRepository passportRepository;

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private VisaApplicationRepository visaApplicationRepository;

    @Autowired
    private ActivityLogRepository activityLogRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    public List<UserResponse> getAllUsers() {
        if (securityUtils.isAdmin()) {
            return mapper.toResponseList(repository.findAll());
        }
        return List.of(mapper.toResponse(
                repository.findById(securityUtils.getCurrentUserId())
                        .orElseThrow(() -> new ResourceNotFoundException(securityUtils.getCurrentUserId()))
        ));
    }

    public UserResponse getUserById(Long id) {
        if (!securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(id)) {
            throw new ResourceNotFoundException(id);
        }
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(user);
    }

    public UserResponse createUser(UserRequest request) {
        User user = mapper.toEntity(request);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setCreatedAt(LocalDateTime.now());
        return mapper.toResponse(repository.save(user));
    }

    public UserResponse updateUser(Long id, UserRequest request) {
        if (!securityUtils.isAdmin() && !securityUtils.getCurrentUserId().equals(id)) {
            throw new ResourceNotFoundException(id);
        }
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setRole(request.getRole());
        return mapper.toResponse(repository.save(user));
    }

    public void deleteUser(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);

        if (tripRepository.existsByUserId(id))
            throw new EntityInUseException("User", "Es existieren noch Trips für diesen User!");
        if (reviewRepository.existsByUserId(id))
            throw new EntityInUseException("User", "Es existieren noch Reviews für diesen User!");
        if (passportRepository.existsByUserId(id))
            throw new EntityInUseException("User", "Es existieren noch Passports für diesen User!");
        if (wishlistRepository.existsByUserId(id))
            throw new EntityInUseException("User", "Es existieren noch Wishlist-Einträge für diesen User!");
        if (visaApplicationRepository.existsByUserId(id))
            throw new EntityInUseException("User", "Es existieren noch VisaApplications für diesen User!");

        repository.deleteById(id);
    }

    public List<UserResponse> getUsersByRole(Role role) {
        return mapper.toResponseList(repository.findByRole(role));
    }

    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }
}