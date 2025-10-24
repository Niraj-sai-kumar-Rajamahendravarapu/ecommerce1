package com.example.ecommerce.controller;

import com.example.ecommerce.dto.AuthResponse;
import com.example.ecommerce.dto.LoginRequest;
import com.example.ecommerce.dto.RegisterRequest;
import com.example.ecommerce.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@Slf4j
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    /**
     * Endpoint for new user registration.
     * @param registerRequest DTO containing new user details (firstName, lastName, email, password)
     * @return ResponseEntity with AuthResponse (JWT, user details) and HTTP 200 OK
     */
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        // The userService.registerUser handles all logic, including password encoding
        // and checking if the email already exists.
        AuthResponse authResponse = userService.registerUser(registerRequest);
        return ResponseEntity.ok(authResponse);
    }

    /**
     * Endpoint for user login.
     * @param loginRequest DTO containing login credentials (email, password)
     * @return ResponseEntity with AuthResponse (new JWT, user details) and HTTP 200 OK
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(@Valid @RequestBody LoginRequest loginRequest) {
        // The userService.loginUser handles authentication via the AuthenticationManager
        // and generates a new token.
        AuthResponse authResponse = userService.loginUser(loginRequest);
        return ResponseEntity.ok(authResponse);
    }
}

