package com.doj0.jwt_based_auth.auth.dto.request;

import com.doj0.jwt_based_auth.user.enums.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 255, message = "Email must not exceed 255 characters")
    private String email; 

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must at least be 6 characters long")
    @Size(max = 150, message = "Password must not exceed 150 characters")
    private String password; 

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 150, message = "First name must be between 2 to 150 characters")
    private String firstName; 

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 150, message = "Last name must be between 2 to 150 characters")
    private String lastName; 

    private UserRole role; 
}
