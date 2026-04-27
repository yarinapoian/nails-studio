package com.example.nails_studio.application.usecase.clients.command;

import com.example.nails_studio.application.command.clients.CreateClientCommand;
import com.example.nails_studio.application.command.clients.handler.CreateClientCommandHandler;
import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreateClientCommandHandlerTest {

    private FakeClientRepository clientRepository;
    private DomainFactory domainFactory;
    private CreateClientCommandHandler createClientCommandHandler;

    @BeforeEach
    void setUp() {
        clientRepository = new FakeClientRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        createClientCommandHandler = new CreateClientCommandHandler(clientRepository, domainFactory);
    }

    @Test
    void handle_validData_returnsSavedClient() {
        String fullName = "Test Client";
        String phoneNumber = "111-222-3333";
        String email = "test@example.com";
        String note = "Test Note";
        CreateClientCommand command = new CreateClientCommand(fullName, phoneNumber, email, note);

        Client createdClient = createClientCommandHandler.handle(command);

        assertNotNull(createdClient);
        assertNotNull(createdClient.getId());
        assertEquals(fullName, createdClient.getFullName());
        assertEquals(email, createdClient.getEmail());

        Client foundClient = clientRepository.findById(createdClient.getId()).orElse(null);
        assertNotNull(foundClient);
        assertEquals(createdClient.getId(), foundClient.getId());
    }

    @Test
    void handle_invalidEmail_throwsIllegalArgumentException() {
        String fullName = "Test Client";
        String phoneNumber = "111-222-3333";
        String email = "invalid-email";
        String note = "Test Note";
        CreateClientCommand command = new CreateClientCommand(fullName, phoneNumber, email, note);

        assertThrows(DomainException.class, () -> {
            createClientCommandHandler.handle(command);
        });
    }

    @Test
    void handle_duplicateEmail_throwsIllegalArgumentException() {
        String fullName = "Test Client";
        String phoneNumber = "111-222-3333";
        String email = "test@example.com";
        String note = "Test Note";
        CreateClientCommand firstCommand = new CreateClientCommand(fullName, phoneNumber, email, note);
        createClientCommandHandler.handle(firstCommand);

        CreateClientCommand secondCommand = new CreateClientCommand("Another Client", "444-555-6666", email, "Another Note");

        assertThrows(DomainException.class, () -> {
            createClientCommandHandler.handle(secondCommand);
        });
    }
}
