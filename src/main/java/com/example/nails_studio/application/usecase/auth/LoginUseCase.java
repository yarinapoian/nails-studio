package com.example.nails_studio.application.usecase.auth;

import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.domain.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@AllArgsConstructor
@Service
public class LoginUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User loginUser(String username, String password) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new DomainException("Invalid username or password");
        }
        User user = userOptional.get();
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new DomainException("Invalid username or password");
        }
        return user;
    }
}
