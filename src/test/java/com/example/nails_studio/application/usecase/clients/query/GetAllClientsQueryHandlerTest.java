package com.example.nails_studio.application.usecase.clients.query;

import com.example.nails_studio.application.query.clients.GetAllClientsQuery;
import com.example.nails_studio.application.query.clients.handler.GetAllClientsQueryHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GetAllClientsQueryHandlerTest {

    private FakeClientRepository clientRepository;
    private DomainFactory domainFactory;
    private GetAllClientsQueryHandler getAllClientsQueryHandler;

    @BeforeEach
    void setUp() {
        clientRepository = new FakeClientRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        getAllClientsQueryHandler = new GetAllClientsQueryHandler(clientRepository);
    }

    @Test
    void handle_clientsExist_returnsAllClients() {
        clientRepository.save(domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note1"));
        clientRepository.save(domainFactory.createClient(null, "Jane Doe", "456", "jane@example.com", "Note2"));

        GetAllClientsQuery query = new GetAllClientsQuery();
        List<Client> clients = getAllClientsQueryHandler.handle(query);

        assertEquals(2, clients.size());
    }

    @Test
    void handle_noClients_returnsEmptyList() {
        GetAllClientsQuery query = new GetAllClientsQuery();
        List<Client> clients = getAllClientsQueryHandler.handle(query);
        assertTrue(clients.isEmpty());
    }
}
