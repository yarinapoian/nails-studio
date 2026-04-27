package com.example.nails_studio.application.command.clients.handler;

import com.example.nails_studio.application.command.clients.CreateClientCommand;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.ClientRepository;
import com.example.nails_studio.domain.factory.DomainFactory;
import org.springframework.stereotype.Component;

@Component
public class CreateClientCommandHandler {

    private final ClientRepository clientRepository;
    private final DomainFactory domainFactory;

    public CreateClientCommandHandler(ClientRepository clientRepository, DomainFactory domainFactory) {
        this.clientRepository = clientRepository;
        this.domainFactory = domainFactory;
    }

    public Client handle(CreateClientCommand command) {
        Client client = domainFactory.createClient(
                null,
                command.getFullName(),
                command.getPhoneNumber(),
                command.getEmail(),
                command.getNote()
        );
        if (clientRepository.findByEmail(command.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Client with this email already exists.");
        }
        return clientRepository.save(client);
    }
}
