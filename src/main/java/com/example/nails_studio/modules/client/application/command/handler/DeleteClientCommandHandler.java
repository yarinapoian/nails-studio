package com.example.nails_studio.modules.client.application.command.handler;

import com.example.nails_studio.modules.client.application.command.DeleteClientCommand;
import com.example.nails_studio.modules.client.domain.repository.ClientRepository;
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
            throw new NoSuchElementException("Client not found");
        }
        clientRepository.deleteById(command.getId());
    }
}

