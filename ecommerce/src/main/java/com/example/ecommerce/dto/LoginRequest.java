package com.example.ecommerce.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

/**
 * Data Transfer Object (DTO) for handling user login credentials.
 * The @Data annotation from Lombok automatically generates getters, setters, 
 * toString(), equals(), and hashCode() methods.
 */
@Data
public class LoginRequest {

    /**
     * The user's email.
     * It must not be empty and must be a valid email format.
     */
    @NotEmpty(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    /**
     * The user's password.
     * It must not be empty.
     */
    @NotEmpty(message = "Password is required")
    private String password;
}

