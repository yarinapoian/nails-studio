package com.example.nails_studio.presentation.controller;

import com.example.nails_studio.application.usecase.clients.CreateClientUseCase;
import com.example.nails_studio.application.usecase.clients.DeleteClientUseCase;
import com.example.nails_studio.application.usecase.clients.GetClientUseCase;
import com.example.nails_studio.application.usecase.clients.UpdateClientUseCase;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.presentation.dto.ClientDto;
import com.example.nails_studio.presentation.mapper.ClientDtoMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
public class ClientController {

    private final CreateClientUseCase createClientUseCase;
    private final GetClientUseCase getClientUseCase;
    private final UpdateClientUseCase updateClientUseCase;
    private final DeleteClientUseCase deleteClientUseCase;
    private final ClientDtoMapper clientDtoMapper;

    @PostMapping("/clients")
    public ResponseEntity<ClientDto> createClient(@RequestBody ClientDto clientDto) {
        Client client = createClientUseCase.createClient(
                clientDto.getFullName(),
                clientDto.getPhoneNumber(),
                clientDto.getEmail(),
                clientDto.getNote()
        );
        return new ResponseEntity<>(clientDtoMapper.toDto(client), HttpStatus.CREATED);
    }

    @GetMapping("/clients/{id}")
    public ResponseEntity<ClientDto> getClientById(@PathVariable Long id) {
        return getClientUseCase.getClientById(id)
                .map(clientDtoMapper::toDto)
                .map(clientDto -> new ResponseEntity<>(clientDto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/clients")
    public ResponseEntity<List<ClientDto>> getAllClients() {
        List<ClientDto> clients = getClientUseCase.getAllClients().stream()
                .map(clientDtoMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(clients, HttpStatus.OK);
    }

    @PutMapping("/clients/{id}")
    public ResponseEntity<ClientDto> updateClient(@PathVariable Long id, @RequestBody ClientDto clientDto) {
        return getClientUseCase.getClientById(id)
                .map(existingClient -> {
                    existingClient.setFullName(clientDto.getFullName());
                    existingClient.setPhoneNumber(clientDto.getPhoneNumber());
                    existingClient.setEmail(clientDto.getEmail());
                    existingClient.setNote(clientDto.getNote());
                    Client updatedClient = updateClientUseCase.updateClient(existingClient);
                    return new ResponseEntity<>(clientDtoMapper.toDto(updatedClient), HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/clients/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        deleteClientUseCase.deleteClientById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
