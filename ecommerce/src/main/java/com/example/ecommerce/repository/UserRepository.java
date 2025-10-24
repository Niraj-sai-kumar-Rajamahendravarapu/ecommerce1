package com.example.ecommerce.repository;

import com.example.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository // Tells Spring this is a repository bean
public interface UserRepository extends JpaRepository<User, Long> {
    // JpaRepository<User, Long> means:
    // "This repository is for the User entity, and its ID is of type Long."
    // It automatically gives us methods like:
    // .save(), .findById(), .findAll(), .deleteById()

    // --- Custom Methods ---
    // Spring Data JPA is smart. It will automatically create the query
    // for these methods just based on their names.

    /**
     * Finds a user by their unique email address.
     * @param email The email to search for.
     * @return An Optional<User> which contains the user if found, or is empty if not.
     */
    Optional<User> findByEmail(String email);

    /**
     * Checks if a user with the given email already exists.
     * This is faster than fetching the whole user object.
     * @param email The email to check.
     * @return true if a user with this email exists, false otherwise.
     */
    boolean existsByEmail(String email);
}

