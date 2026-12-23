package com.doj0.jwt_based_auth.security.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    @Value("${security.jwt.access_secret}")
    private String accessSecret;

    @Value("${security.jwt.access-expiration}")
    private long accessExpiration;

    public String generateAccessToken(UserDetails userDetails) {

        Date now = new Date();

        return Jwts.builder()
            .subject(userDetails.getUsername())
            .issuedAt(now)
            .expiration(new Date(now.getTime() + accessExpiration))
            .signWith(getSignInKey())
            .compact();
    }

    public String extractUsername(String token) {
        return Jwts.parser()
            .verifyWith(getSignInKey())
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .getSubject();
    }

    public boolean isTokenValid(
        String token,
        UserDetails userDetails
    ) {
        String username = extractUsername(token);
        return username.equals(userDetails.getUsername());
    }

    private SecretKey getSignInKey() {
        return Keys.hmacShaKeyFor(
            accessSecret.getBytes()
        );
    }
}
