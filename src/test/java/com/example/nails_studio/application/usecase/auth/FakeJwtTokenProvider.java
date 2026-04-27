package com.example.nails_studio.application.usecase.auth;

import com.example.nails_studio.infrastructure.security.JwtTokenProvider;
import org.springframework.stereotype.Component;

@Component
public class FakeJwtTokenProvider extends JwtTokenProvider {

    @Override
    public String generateToken(String username) {
        return "fake-jwt-token-for-" + username;
    }

    @Override
    public String getUsernameFromToken(String token) {
        if (token.startsWith("fake-jwt-token-for-")) {
            return token.substring("fake-jwt-token-for-".length());
        }
        return null;
    }

    @Override
    public boolean validateToken(String authToken) {
        return authToken.startsWith("fake-jwt-token-for-");
    }
}
