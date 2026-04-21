package com.example.nails_studio.application.usecase.clients;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UpdateClientUseCaseTest {

    private FakeClientRepository clientRepository;
    private DomainFactory domainFactory;
    private UpdateClientUseCase updateClientUseCase;

    @BeforeEach
    void setUp() {
        clientRepository = new FakeClientRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        updateClientUseCase = new UpdateClientUseCase(clientRepository);
    }

    @Test
    void updateClient_existingClient_updatesAndReturnsClient() {
        Client originalClient = domainFactory.createClient(null, "John Doe", "123-456-7890", "john.doe@example.com", "Note");
        clientRepository.save(originalClient);

        originalClient.setFullName("Johnathan Doe");
        originalClient.setNote("Updated Note");

        Client updatedClient = updateClientUseCase.updateClient(originalClient);

        assertNotNull(updatedClient);
        assertEquals(originalClient.getId(), updatedClient.getId());
        assertEquals("Johnathan Doe", updatedClient.getFullName());
        assertEquals("Updated Note", updatedClient.getNote());

        Client foundClient = clientRepository.findById(originalClient.getId()).orElse(null);
        assertNotNull(foundClient);
        assertEquals("Johnathan Doe", foundClient.getFullName());
        assertEquals("Updated Note", foundClient.getNote());
    }

    @Test
    void updateClient_nonExistingClient_createsNewClient() {
        Client newClient = new Client(null, "New Client", "111-222-3333", "new@example.com", "New Note");

        Client savedClient = updateClientUseCase.updateClient(newClient);

        assertNotNull(savedClient);
        assertNotNull(savedClient.getId());
        assertEquals("New Client", savedClient.getFullName());

        Client foundClient = clientRepository.findById(savedClient.getId()).orElse(null);
        assertNotNull(foundClient);
        assertEquals("New Client", foundClient.getFullName());
    }
}
