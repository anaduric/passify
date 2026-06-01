package com.example.passify.activity_log.model.dto;

import com.example.passify.activity_log.model.entity.Action;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityLogResponse {
    private Long id;
    private Long userId;
    private Action action;
    private String entityType;
    private String entityId;
    private LocalDateTime loggedAt;
}