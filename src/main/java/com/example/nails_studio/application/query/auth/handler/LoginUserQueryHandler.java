package com.example.nails_studio.application.query.auth.handler;

import com.example.nails_studio.application.query.auth.LoginUserQuery;
import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.domain.repository.UserRepository;
import com.example.nails_studio.infrastructure.security.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class LoginUserQueryHandler {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public LoginUserQueryHandler(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public String handle(LoginUserQuery query) throws DomainException {
        User user = userRepository.findByUsername(query.getUsername())
                .orElseThrow(() -> new DomainException("Invalid username or password."));

        if (!passwordEncoder.matches(query.getPassword(), user.getPassword())) {
            throw new DomainException("Invalid username or password.");
        }

        return jwtTokenProvider.generateToken(user.getUsername());
    }
}
