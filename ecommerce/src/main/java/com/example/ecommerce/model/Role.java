package com.example.ecommerce.model;

/**
 * Defines the roles a user can have within the system.
 * This enum is used by Spring Security to determine authorization.
 */
public enum Role {
    USER,
    ADMIN
}
