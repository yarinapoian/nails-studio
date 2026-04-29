package com.example.nails_studio.modules.auth.application.command;

public class LoginUserCommand {
    private final String username;
    private final String password;

    public LoginUserCommand(String username, String password) {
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

