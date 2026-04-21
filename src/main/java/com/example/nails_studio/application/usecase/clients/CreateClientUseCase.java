package com.example.nails_studio.application.usecase.clients;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class CreateClientUseCase {

    private final ClientRepository clientRepository;
    private final DomainFactory domainFactory;

    public Client createClient(String fullName, String phoneNumber, String email, String note) {
        Client client = domainFactory.createClient(null, fullName, phoneNumber, email, note);
        return clientRepository.save(client);
    }
}
