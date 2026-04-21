package com.example.nails_studio.presentation.mapper;

import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.presentation.dto.ClientDto;
import org.springframework.stereotype.Component;

@Component
public class ClientDtoMapper {

    public Client toDomain(ClientDto clientDto) {
        if (clientDto == null) {
            return null;
        }
        return new Client(
                clientDto.getId(),
                clientDto.getFullName(),
                clientDto.getPhoneNumber(),
                clientDto.getEmail(),
                clientDto.getNote()
        );
    }

    public ClientDto toDto(Client client) {
        if (client == null) {
            return null;
        }
        ClientDto clientDto = new ClientDto();
        clientDto.setId(client.getId());
        clientDto.setFullName(client.getFullName());
        clientDto.setPhoneNumber(client.getPhoneNumber());
        clientDto.setEmail(client.getEmail());
        clientDto.setNote(client.getNote());
        return clientDto;
    }
}
