package com.example.nails_studio.application.service;

import com.example.nails_studio.application.usecase.auth.CreateUserUseCase;
import com.example.nails_studio.application.usecase.auth.LoginUseCase;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.infrastructure.security.JwtTokenProvider;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {

    private final CreateUserUseCase createUserUseCase;
    private final LoginUseCase loginUseCase;
    private final JwtTokenProvider jwtTokenProvider;

    public User register(String username, String password) {
        return createUserUseCase.createUser(username, password);
    }

    public String login(String username, String password) {
        User user = loginUseCase.loginUser(username, password);
        return jwtTokenProvider.generateToken(user.getUsername());
    }
}
