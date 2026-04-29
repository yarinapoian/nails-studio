package com.example.nails_studio.modules.auth.application.command.handler;

import com.example.nails_studio.modules.auth.application.command.RegisterUserCommand;
import com.example.nails_studio.modules.auth.domain.model.User;
import com.example.nails_studio.modules.auth.domain.repository.UserRepository;
import com.example.nails_studio.modules.auth.infrastructure.security.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class RegisterUserCommandHandler {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserCommandHandler(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User handle(RegisterUserCommand command) {
        if (userRepository.findByUsername(command.getUsername()).isPresent()) {
            throw new IllegalArgumentException("User with this username already exists");
        }

        String encodedPassword = passwordEncoder.encode(command.getPassword());
        User user = new User(null, command.getUsername(), encodedPassword);

        return userRepository.save(user);
    }
}

