package com.example.nails_studio.application.usecase.clients;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GetClientUseCaseTest {

    private FakeClientRepository clientRepository;
    private DomainFactory domainFactory;
    private GetClientUseCase getClientUseCase;

    @BeforeEach
    void setUp() {
        clientRepository = new FakeClientRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        getClientUseCase = new GetClientUseCase(clientRepository);
    }

    @Test
    void getClientById_clientExists_returnsClient() {
        Client client = domainFactory.createClient(null, "John Doe", "123-456-7890", "john.doe@example.com", "Note");
        clientRepository.save(client);

        Optional<Client> foundClient = getClientUseCase.getClientById(client.getId());

        assertTrue(foundClient.isPresent());
        assertEquals(client.getId(), foundClient.get().getId());
    }

    @Test
    void getClientById_clientDoesNotExist_returnsEmptyOptional() {
        Optional<Client> foundClient = getClientUseCase.getClientById(99L);
        assertFalse(foundClient.isPresent());
    }

    @Test
    void getAllClients_clientsExist_returnsAllClients() {
        clientRepository.save(domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note1"));
        clientRepository.save(domainFactory.createClient(null, "Jane Doe", "456", "jane@example.com", "Note2"));

        List<Client> clients = getClientUseCase.getAllClients();

        assertEquals(2, clients.size());
    }

    @Test
    void getAllClients_noClients_returnsEmptyList() {
        List<Client> clients = getClientUseCase.getAllClients();
        assertTrue(clients.isEmpty());
    }
}
