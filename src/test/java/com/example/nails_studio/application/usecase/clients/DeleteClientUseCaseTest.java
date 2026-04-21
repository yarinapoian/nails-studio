package com.example.nails_studio.application.usecase.clients;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeleteClientUseCaseTest {

    private FakeClientRepository clientRepository;
    private DomainFactory domainFactory;
    private DeleteClientUseCase deleteClientUseCase;

    @BeforeEach
    void setUp() {
        clientRepository = new FakeClientRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        deleteClientUseCase = new DeleteClientUseCase(clientRepository);
    }

    @Test
    void deleteClientById_clientExists_clientIsDeleted() {
        Client client = domainFactory.createClient(null, "John Doe", "123-456-7890", "john.doe@example.com", "Note");
        clientRepository.save(client);

        assertTrue(clientRepository.findById(client.getId()).isPresent());

        deleteClientUseCase.deleteClientById(client.getId());

        assertFalse(clientRepository.findById(client.getId()).isPresent());
    }

    @Test
    void deleteClientById_clientDoesNotExist_noError() {
        assertDoesNotThrow(() -> deleteClientUseCase.deleteClientById(99L));
    }
}
