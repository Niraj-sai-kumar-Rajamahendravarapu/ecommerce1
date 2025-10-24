package com.example.ecommerce.security;

import com.example.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service // Tells Spring this is a service bean
@RequiredArgsConstructor // Lombok: auto-generates a constructor for final fields
public class UserDetailsServiceImpl implements UserDetailsService {

    // --- FIX: Removed "= null;" to allow dependency injection ---
    private final UserRepository userRepository;

    /**
     * This method is called by Spring Security when a user tries to authenticate.
     * We use the email as the username.
     */
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // We use our new "findByEmail" method from the UserRepository
        // (Assuming your User model correctly implements UserDetails)
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
    }
}

