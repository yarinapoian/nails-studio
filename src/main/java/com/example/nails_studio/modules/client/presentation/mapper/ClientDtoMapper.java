package com.example.nails_studio.modules.client.presentation.mapper;

import com.example.nails_studio.modules.client.domain.model.Client;
import com.example.nails_studio.modules.client.contracts.ClientDto;
import org.springframework.stereotype.Component;

@Component
public class ClientDtoMapper {
    public ClientDto toDto(Client client) {
        return new ClientDto(
            client.getId(),
            client.getFullName(),
            client.getPhoneNumber(),
            client.getEmail(),
            client.getNote()
        );
    }

    public Client toDomain(ClientDto dto) {
        return new Client(
            dto.getId(),
            dto.getFullName(),
            dto.getPhoneNumber(),
            dto.getEmail(),
            dto.getNote()
        );
    }
}

