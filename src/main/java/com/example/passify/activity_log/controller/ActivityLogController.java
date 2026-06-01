package com.example.passify.activity_log.controller;

import com.example.passify.activity_log.model.dto.ActivityLogResponse;
import com.example.passify.activity_log.service.ActivityLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity-logs")
public class ActivityLogController {

    @Autowired
    private ActivityLogService activityLogService;

    @GetMapping
    public ResponseEntity<List<ActivityLogResponse>> getAllLogs() {
        return ResponseEntity.ok(activityLogService.getAllLogs());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ActivityLogResponse>> getLogsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(activityLogService.getLogsByUser(userId));
    }

    @GetMapping("/entity/{entityType}")
    public ResponseEntity<List<ActivityLogResponse>> getLogsByEntityType(@PathVariable String entityType) {
        return ResponseEntity.ok(activityLogService.getLogsByEntityType(entityType));
    }
}