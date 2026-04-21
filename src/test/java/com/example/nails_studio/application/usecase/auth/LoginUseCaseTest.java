package com.example.nails_studio.application.usecase.auth;

import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class LoginUseCaseTest {

    private FakeUserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private LoginUseCase loginUseCase;

    @BeforeEach
    void setUp() {
        userRepository = new FakeUserRepository();
        passwordEncoder = new FakePasswordEncoder();
        loginUseCase = new LoginUseCase(userRepository, passwordEncoder);
    }

    @Test
    void loginUser_validCredentials_returnsUser() {
        String username = "testuser";
        String rawPassword = "password123";
        User user = new User(1L, username, passwordEncoder.encode(rawPassword));
        userRepository.save(user);

        User loggedInUser = loginUseCase.loginUser(username, rawPassword);

        assertNotNull(loggedInUser);
        assertEquals(username, loggedInUser.getUsername());
    }

    @Test
    void loginUser_invalidUsername_throwsDomainException() {
        String username = "nonexistent";
        String password = "password123";

        DomainException exception = assertThrows(DomainException.class, () -> {
            loginUseCase.loginUser(username, password);
        });
        assertEquals("Invalid username or password", exception.getMessage());
    }

    @Test
    void loginUser_invalidPassword_throwsDomainException() {
        String username = "testuser";
        String rawPassword = "password123";
        User user = new User(1L, username, passwordEncoder.encode(rawPassword));
        userRepository.save(user);

        DomainException exception = assertThrows(DomainException.class, () -> {
            loginUseCase.loginUser(username, "wrongpassword");
        });
        assertEquals("Invalid username or password", exception.getMessage());
    }
}
