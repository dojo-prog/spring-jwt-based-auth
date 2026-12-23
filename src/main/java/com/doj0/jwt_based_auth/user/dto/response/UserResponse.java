package com.doj0.jwt_based_auth.user.dto.response;

import java.time.Instant;
import java.util.UUID;

import com.doj0.jwt_based_auth.user.enums.UserRole;

public record UserResponse(
    UUID id, 
    String email, 
    String firstName, 
    String lastName, 
    UserRole role, 
    Instant createdAt, 
    Instant updatedAt
) {
}