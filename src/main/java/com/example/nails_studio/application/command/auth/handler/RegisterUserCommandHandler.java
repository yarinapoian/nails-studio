package com.example.nails_studio.application.command.auth.handler;

import com.example.nails_studio.application.command.auth.RegisterUserCommand;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.domain.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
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
            throw new IllegalArgumentException("User with this username already exists.");
        }

        if (command.getPassword() == null || command.getPassword().length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters long.");
        }

        User user = new User(
                null,
                command.getUsername(),
                passwordEncoder.encode(command.getPassword())
        );

        return userRepository.save(user);
    }
}
