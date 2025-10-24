package com.example.ecommerce.dto;

import lombok.AllArgsConstructor; // <-- ADD THIS IMPORT
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor // <-- ADD THIS ANNOTATION
public class AuthResponse {

    private String token;
    private Object userId;
    private String email;
    private String role;
}

