package com.doj0.jwt_based_auth.security.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.doj0.jwt_based_auth.security.model.CustomUserDetails;
import com.doj0.jwt_based_auth.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService 
    implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String emali) 
        throws UsernameNotFoundException {
    
        return userRepository.findByEmail(emali)
            .map(CustomUserDetails::new)
            .orElseThrow(() -> 
                new UsernameNotFoundException("User not found")
            );
    }
}
