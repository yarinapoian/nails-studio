package com.example.nails_studio.modules.auth.infrastructure.security;

public interface PasswordEncoder {
    String encode(String password);
    boolean matches(String rawPassword, String encodedPassword);
}

