package com.example.passify.activity_log.mapper;

import com.example.passify.activity_log.model.dto.ActivityLogResponse;
import com.example.passify.activity_log.model.entity.ActivityLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ActivityLogMapper {

    @Mapping(source = "user.id", target = "userId")
    ActivityLogResponse toResponse(ActivityLog activityLog);

    List<ActivityLogResponse> toResponseList(List<ActivityLog> logs);
}