package com.example.nails_studio.application.command.clients.handler;

import com.example.nails_studio.application.command.clients.UpdateClientCommand;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
public class UpdateClientCommandHandler {

    private final ClientRepository clientRepository;

    public UpdateClientCommandHandler(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client handle(UpdateClientCommand command) {
        Client existingClient = clientRepository.findById(command.getId())
                .orElseThrow(() -> new NoSuchElementException("Client not found with ID: " + command.getId()));

        existingClient.setFullName(command.getFullName());
        existingClient.setPhoneNumber(command.getPhoneNumber());
        existingClient.setEmail(command.getEmail());
        existingClient.setNote(command.getNote());

        if (!existingClient.getEmail().equals(command.getEmail()) && clientRepository.findByEmail(command.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Client with this email already exists.");
        }

        return clientRepository.save(existingClient);
    }
}
