package com.doj0.jwt_based_auth.token.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doj0.jwt_based_auth.token.entity.RefreshToken;

public interface RefreshTokenRepository 
    extends JpaRepository<RefreshToken, UUID> {

    Optional<RefreshToken> findByTokenHash(String tokenHash);
}
