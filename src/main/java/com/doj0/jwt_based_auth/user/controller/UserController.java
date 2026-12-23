package com.doj0.jwt_based_auth.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.jwt_based_auth.security.model.CustomUserDetails;
import com.doj0.jwt_based_auth.user.dto.response.UserResponse;
import com.doj0.jwt_based_auth.user.mapper.UserMapper;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserMapper userMapper;

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(
        Authentication authentication
    ) {
        CustomUserDetails userDetails =
            (CustomUserDetails) authentication.getPrincipal();

        return ResponseEntity.ok(
            userMapper.toResponse(
                userDetails.getUser()    
            )
        );
    }

}
