package com.example.passify.user.service;

import com.example.passify.exception.ResourceNotFoundException;
import com.example.passify.user.mapper.UserMapper;
import com.example.passify.user.model.dto.UserRequest;
import com.example.passify.user.model.dto.UserResponse;
import com.example.passify.user.model.entity.Role;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private UserMapper mapper;

    public List<UserResponse> getAllUsers() {
        return mapper.toResponseList(repository.findAll());
    }

    public UserResponse getUserById(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return mapper.toResponse(user);
    }

    public UserResponse createUser(UserRequest request) {
        User user = mapper.toEntity(request);
        user.setPasswordHash(request.getPassword());
        user.setCreatedAt(LocalDateTime.now());
        return mapper.toResponse(repository.save(user));
    }

    public UserResponse updateUser(Long id, UserRequest request) {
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
        repository.deleteById(id);
    }

    public List<UserResponse> getUsersByRole(Role role) {
        return mapper.toResponseList(repository.findByRole(role));
    }

    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }
}