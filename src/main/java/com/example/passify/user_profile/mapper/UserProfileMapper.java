package com.example.passify.user_profile.mapper;

import com.example.passify.user_profile.model.dto.UserProfileRequest;
import com.example.passify.user_profile.model.dto.UserProfileResponse;
import com.example.passify.user_profile.model.entity.UserProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserProfileMapper {

    @Mapping(source = "user.id", target = "userId")
    UserProfileResponse toResponse(UserProfile userProfile);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    UserProfile toEntity(UserProfileRequest request);
}