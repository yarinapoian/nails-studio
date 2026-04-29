package com.example.nails_studio.modules.auth.application.command;

public class RegisterUserCommand {
    private final String username;
    private final String password;

    public RegisterUserCommand(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}

