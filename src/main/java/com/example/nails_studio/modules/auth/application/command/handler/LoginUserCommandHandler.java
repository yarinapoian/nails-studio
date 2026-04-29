package com.example.nails_studio.modules.auth.application.command.handler;

import com.example.nails_studio.modules.auth.application.command.LoginUserCommand;
import com.example.nails_studio.modules.auth.domain.model.User;
import com.example.nails_studio.modules.auth.domain.repository.UserRepository;
import com.example.nails_studio.modules.auth.infrastructure.security.JwtTokenProvider;
import com.example.nails_studio.modules.auth.infrastructure.security.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.NoSuchElementException;

@Component
public class LoginUserCommandHandler {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public LoginUserCommandHandler(UserRepository userRepository, PasswordEncoder passwordEncoder,
                                 JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public String handle(LoginUserCommand command) {
        User user = userRepository.findByUsername(command.getUsername())
            .orElseThrow(() -> new NoSuchElementException("User not found"));

        if (!passwordEncoder.matches(command.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid password");
        }

        return jwtTokenProvider.generateToken(user.getUsername());
    }
}

