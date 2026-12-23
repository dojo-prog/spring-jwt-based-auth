package com.doj0.jwt_based_auth.user.mapper;

import org.springframework.stereotype.Component;

import com.doj0.jwt_based_auth.user.dto.response.UserResponse;
import com.doj0.jwt_based_auth.user.entity.User;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {

        return new UserResponse(
            user.getId(),
            user.getEmail(),
            user.getFirstName(),
            user.getLastName(),
            user.getRole(),
            user.getCreatedAt(),
            user.getUpdatedAt()
        );
    }
}
