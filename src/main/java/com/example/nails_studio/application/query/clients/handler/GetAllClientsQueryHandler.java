package com.example.nails_studio.application.query.clients.handler;

import com.example.nails_studio.application.query.clients.GetAllClientsQuery;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllClientsQueryHandler {

    private final ClientRepository clientRepository;

    public GetAllClientsQueryHandler(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> handle(GetAllClientsQuery query) {
        return clientRepository.findAll();
    }
}
