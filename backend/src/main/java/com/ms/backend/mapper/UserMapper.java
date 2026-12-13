package com.ms.backend.mapper;

import com.ms.backend.dtos.request.UserSignupDto;
import com.ms.backend.dtos.response.UserDto;
import com.ms.backend.entities.User;
import com.ms.backend.entities.types.UserStatus;

public class UserMapper {
    public static User toEntity(UserSignupDto body, String password) {
        return User.builder()
                .name(body.getName())
                .email(body.getEmail())
                .status(UserStatus.ACTIVE)
                .password(password).build();
    }

    public static UserDto toDto(User entity) {
        return UserDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .cityId(entity.getCity() != null ? entity.getCity().getId() : null)
                .email(entity.getEmail()).build();
    }
}
