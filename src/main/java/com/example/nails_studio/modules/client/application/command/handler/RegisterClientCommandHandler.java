package com.example.nails_studio.modules.client.application.command.handler;

import com.example.nails_studio.modules.client.application.command.RegisterClientCommand;
import com.example.nails_studio.modules.client.contracts.ClientRegisteredEvent;
import com.example.nails_studio.modules.client.domain.model.Client;
import com.example.nails_studio.modules.client.domain.repository.ClientRepository;
import com.example.nails_studio.modules.shared.infrastructure.event.EventPublisher;
import org.springframework.stereotype.Component;

@Component
public class RegisterClientCommandHandler {
    private final ClientRepository clientRepository;
    private final EventPublisher eventPublisher;

    public RegisterClientCommandHandler(ClientRepository clientRepository, EventPublisher eventPublisher) {
        this.clientRepository = clientRepository;
        this.eventPublisher = eventPublisher;
    }

    public Client handle(RegisterClientCommand command) {
        if (clientRepository.findByEmail(command.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Client with this email already exists");
        }

        Client client = new Client(
            null,
            command.getFullName(),
            command.getPhoneNumber(),
            command.getEmail(),
            command.getNote()
        );

        Client savedClient = clientRepository.save(client);
        eventPublisher.publish(new ClientRegisteredEvent(
            String.valueOf(savedClient.getId()),
            savedClient.getEmail(),
            savedClient.getFullName()
        ));

        return savedClient;
    }
}

