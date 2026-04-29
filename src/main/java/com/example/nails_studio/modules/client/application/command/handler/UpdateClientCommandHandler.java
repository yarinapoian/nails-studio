package com.example.nails_studio.modules.client.application.command.handler;

import com.example.nails_studio.modules.client.application.command.UpdateClientCommand;
import com.example.nails_studio.modules.client.domain.model.Client;
import com.example.nails_studio.modules.client.domain.repository.ClientRepository;
import org.springframework.stereotype.Component;
import java.util.NoSuchElementException;

@Component
public class UpdateClientCommandHandler {
    private final ClientRepository clientRepository;

    public UpdateClientCommandHandler(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client handle(UpdateClientCommand command) {
        Client client = clientRepository.findById(command.getId())
            .orElseThrow(() -> new NoSuchElementException("Client not found"));

        client.setFullName(command.getFullName());
        client.setPhoneNumber(command.getPhoneNumber());
        client.setEmail(command.getEmail());
        client.setNote(command.getNote());

        return clientRepository.save(client);
    }
}

