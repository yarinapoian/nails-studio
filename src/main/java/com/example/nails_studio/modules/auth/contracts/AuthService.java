package com.example.nails_studio.modules.auth.contracts;

public interface AuthService {
    UserDto register(String username, String password);
    String login(String username, String password);
}

