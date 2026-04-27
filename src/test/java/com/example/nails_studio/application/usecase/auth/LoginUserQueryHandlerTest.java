package com.example.nails_studio.application.usecase.auth;

import com.example.nails_studio.application.query.auth.LoginUserQuery;
import com.example.nails_studio.application.query.auth.handler.LoginUserQueryHandler;
import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class LoginUserQueryHandlerTest {

    private FakeUserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private FakeJwtTokenProvider jwtTokenProvider;
    private LoginUserQueryHandler loginUserQueryHandler;

    @BeforeEach
    void setUp() {
        userRepository = new FakeUserRepository();
        passwordEncoder = new FakePasswordEncoder();
        jwtTokenProvider = new FakeJwtTokenProvider();
        loginUserQueryHandler = new LoginUserQueryHandler(userRepository, passwordEncoder, jwtTokenProvider);
    }

    @Test
    void handle_validCredentials_returnsJwtToken() throws DomainException {
        String username = "testuser";
        String rawPassword = "password123";
        User user = new User(1L, username, passwordEncoder.encode(rawPassword));
        userRepository.save(user);

        LoginUserQuery query = new LoginUserQuery(username, rawPassword);
        String token = loginUserQueryHandler.handle(query);

        assertNotNull(token);
        assertTrue(token.startsWith("fake-jwt-token-for-"));
        assertEquals("fake-jwt-token-for-" + username, token);
    }

    @Test
    void handle_invalidUsername_throwsDomainException() {
        String username = "nonexistent";
        String password = "password123";
        LoginUserQuery query = new LoginUserQuery(username, password);

        DomainException exception = assertThrows(DomainException.class, () -> {
            loginUserQueryHandler.handle(query);
        });
        assertEquals("Invalid username or password.", exception.getMessage());
    }

    @Test
    void handle_invalidPassword_throwsDomainException() {
        String username = "testuser";
        String rawPassword = "password123";
        User user = new User(1L, username, passwordEncoder.encode(rawPassword));
        userRepository.save(user);

        LoginUserQuery query = new LoginUserQuery(username, "wrongpassword");

        DomainException exception = assertThrows(DomainException.class, () -> {
            loginUserQueryHandler.handle(query);
        });
        assertEquals("Invalid username or password.", exception.getMessage());
    }
}
