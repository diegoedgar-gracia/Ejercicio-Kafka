package com.scalian.main.domain.mapper;

import com.scalian.main.domain.entities.User;
import com.scalian.main.domain.request.UserRequest;
import com.scalian.main.domain.response.UserResponse;

public class UserMapper {

    private UserMapper() {}

    public static User toEntity(UserRequest req) {
        return new User(null, req.name());
    }

    public static UserResponse toResponse(User entity) {
        return new UserResponse(entity.getId()
                , entity.getName());
    }
}

