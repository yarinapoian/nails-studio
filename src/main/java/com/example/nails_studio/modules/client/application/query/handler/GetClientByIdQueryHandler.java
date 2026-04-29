package com.example.nails_studio.modules.client.application.query.handler;

import com.example.nails_studio.modules.client.application.query.GetClientByIdQuery;
import com.example.nails_studio.modules.client.domain.model.Client;
import com.example.nails_studio.modules.client.domain.repository.ClientRepository;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class GetClientByIdQueryHandler {
    private final ClientRepository clientRepository;

    public GetClientByIdQueryHandler(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Optional<Client> handle(GetClientByIdQuery query) {
        return clientRepository.findById(query.getId());
    }
}

