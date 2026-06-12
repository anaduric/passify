package com.example.passify.activity_log.service;

import com.example.passify.activity_log.mapper.ActivityLogMapper;
import com.example.passify.activity_log.model.dto.ActivityLogResponse;
import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.model.entity.ActivityLog;
import com.example.passify.activity_log.repository.ActivityLogRepository;
import com.example.passify.user.model.entity.User;
import com.example.passify.user.repository.UserRepository;
import com.example.passify.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActivityLogService {

    @Autowired
    private ActivityLogRepository repository;

    @Autowired
    private ActivityLogMapper mapper;

    @Autowired
    private UserRepository userRepository;

    public void log(Long userId, Action action, String entityType, String entityId) {
        if (userId == null) return;

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(userId));

        ActivityLog log = new ActivityLog();
        log.setUser(user);
        log.setAction(action);
        log.setEntityType(entityType);
        log.setEntityId(entityId);
        log.setLoggedAt(LocalDateTime.now());

        repository.save(log);
    }

    public List<ActivityLogResponse> getLogsByUser(Long userId) {
        return mapper.toResponseList(repository.findByUserId(userId));
    }

    public List<ActivityLogResponse> getLogsByEntityType(String entityType) {
        return mapper.toResponseList(repository.findByEntityType(entityType));
    }

    public List<ActivityLogResponse> getAllLogs() {
        return mapper.toResponseList(repository.findAll());
    }
}