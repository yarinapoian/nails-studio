package com.example.nails_studio.application.usecase.clients.command;

import com.example.nails_studio.application.command.clients.DeleteClientCommand;
import com.example.nails_studio.application.command.clients.handler.DeleteClientCommandHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class DeleteClientCommandHandlerTest {

    private FakeClientRepository clientRepository;
    private DomainFactory domainFactory;
    private DeleteClientCommandHandler deleteClientCommandHandler;

    @BeforeEach
    void setUp() {
        clientRepository = new FakeClientRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        deleteClientCommandHandler = new DeleteClientCommandHandler(clientRepository);
    }

    @Test
    void handle_clientExists_clientIsDeleted() {
        Client client = domainFactory.createClient(null, "John Doe", "123-456-7890", "john.doe@example.com", "Note");
        clientRepository.save(client);

        assertTrue(clientRepository.findById(client.getId()).isPresent());

        DeleteClientCommand command = new DeleteClientCommand(client.getId());
        deleteClientCommandHandler.handle(command);

        assertFalse(clientRepository.findById(client.getId()).isPresent());
    }

    @Test
    void handle_clientDoesNotExist_throwsNoSuchElementException() {
        DeleteClientCommand command = new DeleteClientCommand(99L);
        assertThrows(NoSuchElementException.class, () -> deleteClientCommandHandler.handle(command));
    }
}
