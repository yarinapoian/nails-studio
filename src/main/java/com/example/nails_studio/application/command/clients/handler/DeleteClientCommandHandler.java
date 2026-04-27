package com.example.nails_studio.application.command.clients.handler;

import com.example.nails_studio.application.command.clients.DeleteClientCommand;
import com.example.nails_studio.domain.repository.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
public class DeleteClientCommandHandler {

    private final ClientRepository clientRepository;

    public DeleteClientCommandHandler(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public void handle(DeleteClientCommand command) {
        if (clientRepository.findById(command.getId()).isEmpty()) {
            throw new NoSuchElementException("Client not found with ID: " + command.getId());
        }
        clientRepository.deleteById(command.getId());
    }
}
