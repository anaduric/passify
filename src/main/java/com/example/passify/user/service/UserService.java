package com.example.passify.user.service;

import com.example.passify.config.SecurityUtils;
import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.user.mapper.UserMapper;
import com.example.passify.user.model.dto.UserRequest;
import com.example.passify.user.model.dto.UserResponse;
import com.example.passify.user.model.entity.Role;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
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
        if (!securityUtils.isAdmin()) {
            throw new ResourceNotFoundException(id);
        }
        if (!repository.existsById(id)) throw new ResourceNotFoundException(id);
        repository.deleteById(id);
    }

    public List<UserResponse> getUsersByRole(Role role) {
        return mapper.toResponseList(repository.findByRole(role));
    }

    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }
}