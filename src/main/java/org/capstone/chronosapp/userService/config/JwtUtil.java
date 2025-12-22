package org.capstone.chronosapp.userService.config;

import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.security.Keys;
import org.capstone.chronosapp.userService.entities.User;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.security.Key;

@Configuration
public class JwtUtil {
    public static final Key JWT_KEY = Keys.secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS512);

    public static final long JWT_EXPIRATION = 604800000L; // 7 days in milliseconds

    public static String generateJwtToken(User user) {
        // Create a JWT token using the user details
        JwtBuilder builder = io.jsonwebtoken.Jwts.builder()
                .setSubject(user.getUsername())
                .setIssuedAt(new java.util.Date())
                .setExpiration(new java.util.Date(System.currentTimeMillis() + JWT_EXPIRATION))
                .claim("roles", "ROLE_" + user.getUserRole())
                .claim("userId", user.getId())
                .signWith(JWT_KEY);

        return builder.compact();
    }

    public String extractUsername(String token) {
        return io.jsonwebtoken.Jwts.parserBuilder()
                .setSigningKey(JWT_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        java.util.Date expiration = io.jsonwebtoken.Jwts.parserBuilder()
                .setSigningKey(JWT_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiration.before(new java.util.Date());
    }
}
