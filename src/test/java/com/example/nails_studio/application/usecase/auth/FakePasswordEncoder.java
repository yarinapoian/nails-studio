package com.example.nails_studio.application.usecase.auth;

import org.springframework.security.crypto.password.PasswordEncoder;

public class FakePasswordEncoder implements PasswordEncoder {
    @Override
    public String encode(CharSequence rawPassword) {
        return "{noop}" + rawPassword.toString(); // {noop} prefix for plain text passwords
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return encodedPassword.equals("{noop}" + rawPassword.toString());
    }
}
