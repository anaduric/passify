package com.example.passify.user.mapper;

import com.example.passify.user.model.dto.UserRequest;
import com.example.passify.user.model.dto.UserResponse;
import com.example.passify.user.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    User toEntity(UserRequest userRequest);

    List<UserResponse> toResponseList(List<User> users);
}