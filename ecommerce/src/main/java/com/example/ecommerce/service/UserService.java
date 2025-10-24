package com.example.ecommerce.service;

import com.example.ecommerce.dto.AuthResponse;
import com.example.ecommerce.dto.LoginRequest;
import com.example.ecommerce.dto.RegisterRequest;
import com.example.ecommerce.model.User;

import java.util.List;

/**
 * Interface defining the contract for user-related operations.
 */
public interface UserService {

    /**
     * Registers a new user.
     * @param registerRequest DTO with new user data
     * @return AuthResponse containing a JWT and user info
     */
    AuthResponse registerUser(RegisterRequest registerRequest);

    /**
     * Authenticates a user and provides a new JWT.
     * @param loginRequest DTO with login credentials
     * @return AuthResponse containing a new JWT and user info
     */
    AuthResponse loginUser(LoginRequest loginRequest);

    /**
     * Finds a user by their ID (for admin use).
     * @param id The user's ID
     * @return The User object or null if not found
     */
    User findUserById(Long id);

    /**
     * Finds all users (for admin use).
     * @return A list of all User objects
     */
    List<User> findAll();
}

	