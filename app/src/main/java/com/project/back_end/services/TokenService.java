package com.project.back_end.services;

import org.springframework.stereotype.Service;
import java.util.UUID;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenService {

    private final Map<String, String> activeTokens = new ConcurrentHashMap<>();

    // Generate authentication token
    public String generateToken(String username) {
        String token = UUID.randomUUID().toString();
        activeTokens.put(token, username);
        return token;
    }

    // Validate token
    public boolean validateToken(String token) {
        return token != null && activeTokens.containsKey(token);
    }

    // Get username using token
    public String getUsernameFromToken(String token) {
        return activeTokens.get(token);
    }

    // Remove token during logout
    public void invalidateToken(String token) {
        activeTokens.remove(token);
    }

    // Check whether token belongs to a user
    public boolean isTokenValidForUser(String token, String username) {
        return username != null &&
               username.equals(activeTokens.get(token));
    }
}
