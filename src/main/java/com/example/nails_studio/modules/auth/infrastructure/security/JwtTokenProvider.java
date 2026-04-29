package com.example.nails_studio.modules.auth.infrastructure.security;

public interface JwtTokenProvider {
    String generateToken(String username);
    String getUsernameFromToken(String token);
    boolean validateToken(String token);
}

