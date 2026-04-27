package com.example.nails_studio.application.usecase.auth;

import com.example.nails_studio.application.command.auth.RegisterUserCommand;
import com.example.nails_studio.application.command.auth.handler.RegisterUserCommandHandler;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class RegisterUserCommandHandlerTest {

    private FakeUserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private RegisterUserCommandHandler registerUserCommandHandler;

    @BeforeEach
    void setUp() {
        userRepository = new FakeUserRepository();
        passwordEncoder = new FakePasswordEncoder();
        registerUserCommandHandler = new RegisterUserCommandHandler(userRepository, passwordEncoder);
    }

    @Test
    void handle_validData_returnsSavedUserWithEncodedPassword() {
        String username = "testuser";
        String password = "password123";
        RegisterUserCommand command = new RegisterUserCommand(username, password);

        User createdUser = registerUserCommandHandler.handle(command);

        assertNotNull(createdUser);
        assertNotNull(createdUser.getId());
        assertEquals(username, createdUser.getUsername());
        assertTrue(createdUser.getPassword().startsWith("{noop}"));
        assertNotEquals(password, createdUser.getPassword());

        User foundUser = userRepository.findByUsername(username).orElse(null);
        assertNotNull(foundUser);
        assertEquals(createdUser.getId(), foundUser.getId());
        assertEquals(createdUser.getPassword(), foundUser.getPassword());
    }

    @Test
    void handle_duplicateUsername_throwsIllegalArgumentException() {
        String username = "existinguser";
        String password = "password123";
        registerUserCommandHandler.handle(new RegisterUserCommand(username, password));

        assertThrows(IllegalArgumentException.class, () -> {
            registerUserCommandHandler.handle(new RegisterUserCommand(username, "anotherpass"));
        });
    }

    @Test
    void handle_shortPassword_throwsIllegalArgumentException() {
        String username = "newuser";
        String password = "short";
        RegisterUserCommand command = new RegisterUserCommand(username, password);

        assertThrows(IllegalArgumentException.class, () -> {
            registerUserCommandHandler.handle(command);
        });
    }
}
