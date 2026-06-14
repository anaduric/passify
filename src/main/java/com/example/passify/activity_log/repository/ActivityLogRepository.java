package com.example.passify.activity_log.repository;

import com.example.passify.activity_log.model.entity.Action;
import com.example.passify.activity_log.model.entity.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
    List<ActivityLog> findByUserId(Long userId);

    List<ActivityLog> findByEntityType(String entityType);

    List<ActivityLog> findByAction(Action action);
}