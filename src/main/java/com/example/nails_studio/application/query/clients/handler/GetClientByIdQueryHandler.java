package com.example.nails_studio.application.query.clients.handler;

import com.example.nails_studio.application.query.clients.GetClientByIdQuery;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GetClientByIdQueryHandler {

    private final ClientRepository clientRepository;

    public GetClientByIdQueryHandler(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Optional<Client> handle(GetClientByIdQuery query) {
        return clientRepository.findById(query.getClientId());
    }
}
