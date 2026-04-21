package com.example.nails_studio.application.usecase.clients;

import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UpdateClientUseCase {

    private final ClientRepository clientRepository;

    public Client updateClient(Client client) {
        return clientRepository.save(client);
    }
}
