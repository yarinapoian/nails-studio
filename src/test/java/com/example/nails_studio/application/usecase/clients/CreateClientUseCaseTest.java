package com.example.nails_studio.application.usecase.clients;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreateClientUseCaseTest {

    private FakeClientRepository clientRepository;
    private DomainFactory domainFactory;
    private CreateClientUseCase createClientUseCase;

    @BeforeEach
    void setUp() {
        clientRepository = new FakeClientRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        createClientUseCase = new CreateClientUseCase(clientRepository, domainFactory);
    }

    @Test
    void createClient_validData_returnsSavedClient() {
        String fullName = "Test Client";
        String phoneNumber = "111-222-3333";
        String email = "test@example.com";
        String note = "Test Note";

        Client createdClient = createClientUseCase.createClient(fullName, phoneNumber, email, note);

        assertNotNull(createdClient);
        assertNotNull(createdClient.getId());
        assertEquals(fullName, createdClient.getFullName());
        assertEquals(email, createdClient.getEmail());

        Client foundClient = clientRepository.findById(createdClient.getId()).orElse(null);
        assertNotNull(foundClient);
        assertEquals(createdClient.getId(), foundClient.getId());
    }

    @Test
    void createClient_invalidEmail_throwsDomainException() {
        String fullName = "Test Client";
        String phoneNumber = "111-222-3333";
        String email = "invalid-email";
        String note = "Test Note";

        assertThrows(com.example.nails_studio.domain.exception.DomainException.class, () -> {
            createClientUseCase.createClient(fullName, phoneNumber, email, note);
        });
    }

    @Test
    void createClient_duplicateEmail_throwsDomainException() {
        String fullName = "Test Client";
        String phoneNumber = "111-222-3333";
        String email = "test@example.com";
        String note = "Test Note";

        createClientUseCase.createClient(fullName, phoneNumber, email, note);

        assertThrows(com.example.nails_studio.domain.exception.DomainException.class, () -> {
            createClientUseCase.createClient("Another Client", "444-555-6666", email, "Another Note");
        });
    }
}
