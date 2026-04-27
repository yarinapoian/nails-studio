package com.example.nails_studio.application.usecase.clients.command;

import com.example.nails_studio.application.command.clients.UpdateClientCommand;
import com.example.nails_studio.application.command.clients.handler.UpdateClientCommandHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class UpdateClientCommandHandlerTest {

    private FakeClientRepository clientRepository;
    private DomainFactory domainFactory;
    private UpdateClientCommandHandler updateClientCommandHandler;

    @BeforeEach
    void setUp() {
        clientRepository = new FakeClientRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        updateClientCommandHandler = new UpdateClientCommandHandler(clientRepository);
    }

    @Test
    void handle_existingClient_updatesAndReturnsClient() {
        Client originalClient = domainFactory.createClient(null, "John Doe", "123-456-7890", "john.doe@example.com", "Note");
        clientRepository.save(originalClient);

        String updatedFullName = "Johnathan Doe";
        String updatedNote = "Updated Note";
        UpdateClientCommand command = new UpdateClientCommand(
                originalClient.getId(),
                updatedFullName,
                originalClient.getPhoneNumber(),
                originalClient.getEmail(),
                updatedNote
        );

        Client updatedClient = updateClientCommandHandler.handle(command);

        assertNotNull(updatedClient);
        assertEquals(originalClient.getId(), updatedClient.getId());
        assertEquals(updatedFullName, updatedClient.getFullName());
        assertEquals(updatedNote, updatedClient.getNote());

        Client foundClient = clientRepository.findById(originalClient.getId()).orElse(null);
        assertNotNull(foundClient);
        assertEquals(updatedFullName, foundClient.getFullName());
        assertEquals(updatedNote, foundClient.getNote());
    }

    @Test
    void handle_nonExistingClient_throwsNoSuchElementException() {
        UpdateClientCommand command = new UpdateClientCommand(
                99L,
                "Non Existent",
                "111-222-3333",
                "nonexistent@example.com",
                "Note"
        );

        assertThrows(NoSuchElementException.class, () -> {
            updateClientCommandHandler.handle(command);
        });
    }
}
