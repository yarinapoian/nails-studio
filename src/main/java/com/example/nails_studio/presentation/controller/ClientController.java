package com.example.nails_studio.presentation.controller;

import com.example.nails_studio.application.command.clients.CreateClientCommand;
import com.example.nails_studio.application.command.clients.DeleteClientCommand;
import com.example.nails_studio.application.command.clients.UpdateClientCommand;
import com.example.nails_studio.application.command.clients.handler.CreateClientCommandHandler;
import com.example.nails_studio.application.command.clients.handler.DeleteClientCommandHandler;
import com.example.nails_studio.application.command.clients.handler.UpdateClientCommandHandler;
import com.example.nails_studio.application.query.clients.GetAllClientsQuery;
import com.example.nails_studio.application.query.clients.GetClientByIdQuery;
import com.example.nails_studio.application.query.clients.handler.GetAllClientsQueryHandler;
import com.example.nails_studio.application.query.clients.handler.GetClientByIdQueryHandler;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.presentation.dto.ClientDto;
import com.example.nails_studio.presentation.mapper.ClientDtoMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
public class ClientController {

    private final CreateClientCommandHandler createClientCommandHandler;
    private final UpdateClientCommandHandler updateClientCommandHandler;
    private final DeleteClientCommandHandler deleteClientCommandHandler;
    private final GetClientByIdQueryHandler getClientByIdQueryHandler;
    private final GetAllClientsQueryHandler getAllClientsQueryHandler;
    private final ClientDtoMapper clientDtoMapper;

    @PostMapping("/clients")
    public ResponseEntity<ClientDto> createClient(@RequestBody ClientDto clientDto) {
        try {
            CreateClientCommand command = new CreateClientCommand(
                    clientDto.getFullName(),
                    clientDto.getPhoneNumber(),
                    clientDto.getEmail(),
                    clientDto.getNote()
            );
            Client client = createClientCommandHandler.handle(command);
            return new ResponseEntity<>(clientDtoMapper.toDto(client), HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.CONFLICT);
        }
    }

    @GetMapping("/clients/{id}")
    public ResponseEntity<ClientDto> getClientById(@PathVariable Long id) {
        GetClientByIdQuery query = new GetClientByIdQuery(id);
        return getClientByIdQueryHandler.handle(query)
                .map(clientDtoMapper::toDto)
                .map(clientDto -> new ResponseEntity<>(clientDto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/clients")
    public ResponseEntity<List<ClientDto>> getAllClients() {
        GetAllClientsQuery query = new GetAllClientsQuery();
        List<ClientDto> clients = getAllClientsQueryHandler.handle(query).stream()
                .map(clientDtoMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(clients, HttpStatus.OK);
    }

    @PutMapping("/clients/{id}")
    public ResponseEntity<ClientDto> updateClient(@PathVariable Long id, @RequestBody ClientDto clientDto) {
        try {
            UpdateClientCommand command = new UpdateClientCommand(
                    id,
                    clientDto.getFullName(),
                    clientDto.getPhoneNumber(),
                    clientDto.getEmail(),
                    clientDto.getNote()
            );
            Client updatedClient = updateClientCommandHandler.handle(command);
            return new ResponseEntity<>(clientDtoMapper.toDto(updatedClient), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping("/clients/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        try {
            DeleteClientCommand command = new DeleteClientCommand(id);
            deleteClientCommandHandler.handle(command);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
