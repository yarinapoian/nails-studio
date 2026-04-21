package com.example.nails_studio.infrastructure.mapper;

import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.infrastructure.models.ClientEntity;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toDomain(ClientEntity clientEntity) {
        if (clientEntity == null) {
            return null;
        }
        return new Client(
                clientEntity.getClient_id(),
                clientEntity.getFullName(),
                clientEntity.getPhoneNumber(),
                clientEntity.getEmail(),
                clientEntity.getNote()
        );
    }

    public ClientEntity toEntity(Client client) {
        if (client == null) {
            return null;
        }
        ClientEntity clientEntity = new ClientEntity();
        clientEntity.setClient_id(client.getId());
        clientEntity.setFullName(client.getFullName());
        clientEntity.setPhoneNumber(client.getPhoneNumber());
        clientEntity.setEmail(client.getEmail());
        clientEntity.setNote(client.getNote());
        return clientEntity;
    }
}
