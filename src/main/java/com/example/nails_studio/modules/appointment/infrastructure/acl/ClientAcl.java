package com.example.nails_studio.modules.appointment.infrastructure.acl;

import com.example.nails_studio.modules.client.contracts.ClientService;
import com.example.nails_studio.modules.client.contracts.ClientDto;
import com.example.nails_studio.modules.appointment.domain.model.ClientReference;
import org.springframework.stereotype.Component;
import java.util.NoSuchElementException;

@Component
public class ClientAcl {
    private final ClientService clientService;

    public ClientAcl(ClientService clientService) {
        this.clientService = clientService;
    }

    public ClientReference createClientReference(Long clientId) {
        try {
            ClientDto clientDto = clientService.getClient(clientId);
            if (clientDto == null) {
                throw new NoSuchElementException("Client not found with ID: " + clientId);
            }
            return new ClientReference(clientId);
        } catch (Exception e) {
            throw new NoSuchElementException("Client not found with ID: " + clientId);
        }
    }

    public boolean clientExists(Long clientId) {
        try {
            clientService.getClient(clientId);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getClientEmail(Long clientId) {
        ClientDto clientDto = clientService.getClient(clientId);
        return clientDto.getEmail();
    }

    public String getClientName(Long clientId) {
        ClientDto clientDto = clientService.getClient(clientId);
        return clientDto.getFullName();
    }
}

