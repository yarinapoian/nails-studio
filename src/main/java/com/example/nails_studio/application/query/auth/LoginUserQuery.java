package com.example.nails_studio.application.query.auth;

public class LoginUserQuery {
    private String username;
    private String password;

    public LoginUserQuery(String username, String password) {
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
