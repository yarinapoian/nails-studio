package com.example.nails_studio.application.command.auth;

public class RegisterUserCommand {
    private String username;
    private String password;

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
