package com.example.nails_studio.application.usecase.auth;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class CreateUserUseCaseTest {

    private FakeUserRepository userRepository;
    private DomainFactory domainFactory;
    private PasswordEncoder passwordEncoder;
    private CreateUserUseCase createUserUseCase;

    @BeforeEach
    void setUp() {
        userRepository = new FakeUserRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), userRepository);
        passwordEncoder = new FakePasswordEncoder();
        createUserUseCase = new CreateUserUseCase(userRepository, domainFactory, passwordEncoder);
    }

    @Test
    void createUser_validData_returnsSavedUserWithEncodedPassword() {
        String username = "testuser";
        String password = "password123";

        User createdUser = createUserUseCase.createUser(username, password);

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
    void createUser_duplicateUsername_throwsDomainException() {
        String username = "existinguser";
        String password = "password123";
        createUserUseCase.createUser(username, password);

        assertThrows(com.example.nails_studio.domain.exception.DomainException.class, () -> {
            createUserUseCase.createUser(username, "anotherpass");
        });
    }

    @Test
    void createUser_shortPassword_throwsDomainException() {
        String username = "newuser";
        String password = "short";

        assertThrows(com.example.nails_studio.domain.exception.DomainException.class, () -> {
            createUserUseCase.createUser(username, password);
        });
    }
}
