package com.doj0.jwt_based_auth.auth.service;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.doj0.jwt_based_auth.auth.dto.request.LoginRequest;
import com.doj0.jwt_based_auth.auth.dto.request.RegisterRequest;
import com.doj0.jwt_based_auth.auth.dto.response.AuthResponse;
import com.doj0.jwt_based_auth.security.model.CustomUserDetails;
import com.doj0.jwt_based_auth.security.service.JwtService;
import com.doj0.jwt_based_auth.token.service.RefreshTokenService;
import com.doj0.jwt_based_auth.user.entity.User;
import com.doj0.jwt_based_auth.user.enums.UserRole;
import com.doj0.jwt_based_auth.user.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService; 
    private final RefreshTokenService refreshTokenService;

    @Transactional
    public AuthResponse register(RegisterRequest req) {

        String email = req.getEmail().trim()
            .toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                "This email is already used"
            );
        }

        int passwordByteLength = req.getPassword()
            .getBytes(StandardCharsets.UTF_8).length;

        if (passwordByteLength > 72) {
            throw new IllegalArgumentException(
                "Password must not exceed 72 bytes"
            );
        }

        User user = new User();
        
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setRole(req.getRole() != null
            ? req.getRole()
            : UserRole.USER
        );

        userRepository.save(user);

        return generateTokens(user);
    }

    @Transactional
    public AuthResponse login(LoginRequest req) {

        String email = req.getEmail().trim()
            .toLowerCase(Locale.ROOT);

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                email, 
                req.getPassword()
            )
        );

        CustomUserDetails userDetails =
            (CustomUserDetails) userDetailsService.loadUserByUsername(
                    email
                );

        return generateTokens(userDetails.getUser());
    }

    @Transactional
    public AuthResponse refresh(String rawRefreshToken) {

        User user = refreshTokenService.rotate(rawRefreshToken);
        return generateTokens(user);
    }

    @Transactional
    public void logout(String rawRefreshToken) {
        refreshTokenService.revoke(rawRefreshToken);
    }

    // Helper

    private AuthResponse generateTokens(User user) {

        UserDetails userDetails = 
            userDetailsService.loadUserByUsername(user.getEmail());

        String accessToken = 
            jwtService.generateAccessToken(userDetails);

        String refreshToken = 
            refreshTokenService.create(user);

        return new AuthResponse(
            accessToken,
            refreshToken,
            "Bearer"
        );
    }
}
