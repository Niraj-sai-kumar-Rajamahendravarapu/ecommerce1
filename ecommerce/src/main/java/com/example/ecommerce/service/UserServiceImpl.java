package com.example.ecommerce.service;

// --- Check all these imports ---
import com.example.ecommerce.dto.AuthResponse;
import com.example.ecommerce.dto.LoginRequest;
import com.example.ecommerce.dto.RegisterRequest;
import com.example.ecommerce.exception.EmailAlreadyExistsException;
import com.example.ecommerce.model.Role;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service; // <-- THE MOST IMPORTANT IMPORT
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service // <-- THE MOST IMPORTANT ANNOTATION
@RequiredArgsConstructor
@Slf4j
// --- FIX: Removed the 'abstract' keyword ---
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional
    public AuthResponse registerUser(RegisterRequest registerRequest) {
        log.info("Attempting to register user with email: {}", registerRequest.getEmail());

        if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
            log.warn("Registration failed: Email already exists - {}", registerRequest.getEmail());
            throw new EmailAlreadyExistsException("Email is already in use.");
        }

        User user = new User();
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        user.setEmail(registerRequest.getEmail());

        String rawPassword = registerRequest.getPassword();
        String hashedPassword = passwordEncoder.encode(rawPassword);
        log.info("Registering user [{}]. Raw password: [{}], Hashed password: [{}]",
            user.getEmail(), rawPassword, hashedPassword);

        user.setPassword(hashedPassword);
        user.setRole(Role.USER); // Default to USER role

        userRepository.save(user);
        log.info("User registered successfully with ID: {}", user.getId());

        // Log them in directly after registration
        String token = jwtUtil.generateToken(user);

        return new AuthResponse(
            token,
            user.getId(),
            user.getEmail(),
            user.getRole().name()
        );
    }

    @Override
    public AuthResponse loginUser(LoginRequest loginRequest) {
        log.info("Attempting to login user: {}", loginRequest.getEmail());

        try {
            log.info("Authenticating with email: [{}] and password: [{}]",
                loginRequest.getEmail(), loginRequest.getPassword());

            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getEmail(),
                    loginRequest.getPassword()
                )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            User user = (User) authentication.getPrincipal();
            String token = jwtUtil.generateToken(user);

            log.info("User login successful: {}", user.getEmail());

            return new AuthResponse(
                token,
                user.getId(),
                user.getEmail(),
                user.getRole().name()
            );

        } catch (BadCredentialsException e) {
            log.error("Login failed: Bad credentials for email: {}", loginRequest.getEmail());
            throw new BadCredentialsException("Invalid email or password.");
        } catch (Exception e) {
            log.error("Login failed for user: {}. Error: {}", loginRequest.getEmail(), e.getMessage());
            throw new RuntimeException("Login failed. Please try again.");
        }
    }

    @Override
    public User findUserById(Long id) {
        // We'll implement this properly later
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public List<User> findAll() {
        // We'll implement this properly later
        return userRepository.findAll();
    }
}
