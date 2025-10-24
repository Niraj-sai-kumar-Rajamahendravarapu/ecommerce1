package com.example.ecommerce.security;

import com.example.ecommerce.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {

    // This secret key should be loaded from application.properties
    // It must be a long, random, and strong string (Base64 encoded)
    @Value("${jwt.secret}")
    private String JWT_SECRET;

    // Token expiration time (e.g., 10 hours)
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 10; // 10 hours in ms

    // --- Token Generation ---

    /**
     * Generates a new JWT for the given user.
     */
    public String generateToken(User userDetails) {
        Map<String, Object> claims = new HashMap<>();
        // Add custom claims, e.g., roles
        claims.put("role", userDetails.getRole().name());
        claims.put("userId", userDetails.getId());
        
        return createToken(claims, userDetails.getEmail());
    }

    private String createToken(Map<String, Object> claims, String subject) {
        Date now = new Date();
        Date expirationDate = new Date(now.getTime() + EXPIRATION_TIME);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject) // The "subject" is the user's email
                .setIssuedAt(now)
                .setExpiration(expirationDate)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // --- Token Validation and Parsing ---

    /**
     * Validates the token against the UserDetails.
     */
    public boolean validateToken(String token, UserDetails userDetails) {
        final String email = extractUsername(token);
        return (email.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    /**
     * Extracts the username (email) from the token.
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Extracts the expiration date from the token.
     */
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * Generic method to extract any claim from the token.
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * Checks if the token has expired.
     */
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * Gets the signing key used for validating the token signature.
     */
    private Key getSigningKey() {
        // We use the Base64-decoded secret to create the key
        byte[] keyBytes = io.jsonwebtoken.io.Decoders.BASE64.decode(JWT_SECRET);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
