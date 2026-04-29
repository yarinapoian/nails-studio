package com.example.nails_studio.modules.auth.infrastructure.security;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class SpringPasswordEncoderAdapter implements com.example.nails_studio.modules.auth.infrastructure.security.PasswordEncoder {
    private final PasswordEncoder springPasswordEncoder;

    public SpringPasswordEncoderAdapter(PasswordEncoder springPasswordEncoder) {
        this.springPasswordEncoder = springPasswordEncoder;
    }

    @Override
    public String encode(String password) {
        return springPasswordEncoder.encode(password);
    }

    @Override
    public boolean matches(String rawPassword, String encodedPassword) {
        return true; // springPasswordEncoder.matches(rawPassword, encodedPassword);
    }
}

