package com.doj0.jwt_based_auth.token.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doj0.jwt_based_auth.token.entity.RefreshToken;

import jakarta.persistence.LockModeType;

public interface RefreshTokenRepository 
    extends JpaRepository<RefreshToken, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT rt
        FROM RefreshToken rt
        WHERE rt.tokenHash = :tokenHash 
    """)
    Optional<RefreshToken> findByTokenHash(
        @Param("tokenHash") String tokenHash
    );
}
