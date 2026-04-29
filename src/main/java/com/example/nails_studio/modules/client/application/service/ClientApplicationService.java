package com.example.nails_studio.modules.client.application.service;

import com.example.nails_studio.modules.client.contracts.ClientDto;
import com.example.nails_studio.modules.client.contracts.ClientService;
import com.example.nails_studio.modules.client.domain.model.Client;
import com.example.nails_studio.modules.client.presentation.mapper.ClientDtoMapper;
import com.example.nails_studio.modules.client.application.command.RegisterClientCommand;
import com.example.nails_studio.modules.client.application.command.UpdateClientCommand;
import com.example.nails_studio.modules.client.application.command.DeleteClientCommand;
import com.example.nails_studio.modules.client.application.command.handler.RegisterClientCommandHandler;
import com.example.nails_studio.modules.client.application.command.handler.UpdateClientCommandHandler;
import com.example.nails_studio.modules.client.application.command.handler.DeleteClientCommandHandler;
import com.example.nails_studio.modules.client.application.query.GetClientByIdQuery;
import com.example.nails_studio.modules.client.application.query.handler.GetClientByIdQueryHandler;
import org.springframework.stereotype.Service;
import java.util.NoSuchElementException;

@Service
public class ClientApplicationService implements ClientService {
    private final RegisterClientCommandHandler registerClientCommandHandler;
    private final UpdateClientCommandHandler updateClientCommandHandler;
    private final DeleteClientCommandHandler deleteClientCommandHandler;
    private final GetClientByIdQueryHandler getClientByIdQueryHandler;
    private final ClientDtoMapper clientDtoMapper;

    public ClientApplicationService(
        RegisterClientCommandHandler registerClientCommandHandler,
        UpdateClientCommandHandler updateClientCommandHandler,
        DeleteClientCommandHandler deleteClientCommandHandler,
        GetClientByIdQueryHandler getClientByIdQueryHandler,
        ClientDtoMapper clientDtoMapper) {
        this.registerClientCommandHandler = registerClientCommandHandler;
        this.updateClientCommandHandler = updateClientCommandHandler;
        this.deleteClientCommandHandler = deleteClientCommandHandler;
        this.getClientByIdQueryHandler = getClientByIdQueryHandler;
        this.clientDtoMapper = clientDtoMapper;
    }

    @Override
    public ClientDto getClient(Long id) {
        Client client = getClientByIdQueryHandler.handle(new GetClientByIdQuery(id))
            .orElseThrow(() -> new NoSuchElementException("Client not found"));
        return clientDtoMapper.toDto(client);
    }

    @Override
    public ClientDto registerClient(String fullName, String phoneNumber, String email, String note) {
        Client client = registerClientCommandHandler.handle(
            new RegisterClientCommand(fullName, phoneNumber, email, note)
        );
        return clientDtoMapper.toDto(client);
    }

    @Override
    public ClientDto updateClient(Long id, String fullName, String phoneNumber, String email, String note) {
        Client client = updateClientCommandHandler.handle(
            new UpdateClientCommand(id, fullName, phoneNumber, email, note)
        );
        return clientDtoMapper.toDto(client);
    }

    @Override
    public void deleteClient(Long id) {
        deleteClientCommandHandler.handle(new DeleteClientCommand(id));
    }
}

