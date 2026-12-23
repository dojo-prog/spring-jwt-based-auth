package com.doj0.jwt_based_auth.auth.dto.response;

public record AuthResponse(
    String accessToken, 
    String refreshToken, 
    String tokenType
) {}
