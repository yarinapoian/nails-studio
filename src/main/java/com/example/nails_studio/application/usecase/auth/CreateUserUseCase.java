package com.example.nails_studio.application.usecase.auth;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.domain.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class CreateUserUseCase {

    private final UserRepository userRepository;
    private final DomainFactory domainFactory;
    private final PasswordEncoder passwordEncoder;

    public User createUser(String username, String password) {
        User user = domainFactory.createUser(null, username, password);
        String encodedPassword = passwordEncoder.encode(password);
        user.setPassword(encodedPassword);

        return userRepository.save(user);
    }
}
