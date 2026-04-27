package com.example.nails_studio.application.usecase.clients.query;

import com.example.nails_studio.application.query.clients.GetClientByIdQuery;
import com.example.nails_studio.application.query.clients.handler.GetClientByIdQueryHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GetClientByIdQueryHandlerTest {

    private FakeClientRepository clientRepository;
    private DomainFactory domainFactory;
    private GetClientByIdQueryHandler getClientByIdQueryHandler;

    @BeforeEach
    void setUp() {
        clientRepository = new FakeClientRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        getClientByIdQueryHandler = new GetClientByIdQueryHandler(clientRepository);
    }

    @Test
    void handle_clientExists_returnsClient() {
        Client client = domainFactory.createClient(null, "John Doe", "123-456-7890", "john.doe@example.com", "Note");
        clientRepository.save(client);

        GetClientByIdQuery query = new GetClientByIdQuery(client.getId());
        Optional<Client> foundClient = getClientByIdQueryHandler.handle(query);

        assertTrue(foundClient.isPresent());
        assertEquals(client.getId(), foundClient.get().getId());
    }

    @Test
    void handle_clientDoesNotExist_returnsEmptyOptional() {
        GetClientByIdQuery query = new GetClientByIdQuery(99L);
        Optional<Client> foundClient = getClientByIdQueryHandler.handle(query);
        assertFalse(foundClient.isPresent());
    }
}
