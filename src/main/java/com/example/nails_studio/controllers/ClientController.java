package com.example.nails_studio.controllers;

import com.example.nails_studio.controllers.requests.CreateClientRequest;
import com.example.nails_studio.controllers.requests.UpdateClientRequest;
import com.example.nails_studio.models.Client;
import com.example.nails_studio.repositories.ClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
public class ClientController {
    private final ClientRepository clientRepository;
    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping("/clients")
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @GetMapping("/clients/{id}")
    public Client getClientById(@PathVariable("id") Long id) {
        return clientRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "клієнта не виявлено)"));
    }

    @PostMapping("/clients")
    public Client postCreateClient(@RequestBody CreateClientRequest request) {
        request.validate();

        if (clientRepository.findByPhoneNumber(request.getPhoneNumber()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Клієнт з таким номером телефону вже існує");
        }

        Client clientToCreate = new Client();
        clientToCreate.setFullName(request.getFullName());
        clientToCreate.setPhoneNumber(request.getPhoneNumber());
        clientToCreate.setEmail(request.getEmail());
        clientToCreate.setNote(request.getNote());

        clientRepository.save(clientToCreate);
        return clientToCreate;
    }

    @PutMapping("/clients/{id}")
    public Client putUpdateClient(@RequestBody UpdateClientRequest request, @PathVariable("id") Long id) {
        request.validate();

        Optional<Client> existingClient = clientRepository.findByPhoneNumber(request.getPhoneNumber());
        if (existingClient.isPresent() && !existingClient.get().getClient_id().equals(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Клієнт з таким номером телефону вже існує");
        }

        Client clientToUpdate = clientRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "клієнта не виявлено)"));
        clientToUpdate.setFullName(request.getFullName());
        clientToUpdate.setPhoneNumber(request.getPhoneNumber());
        clientToUpdate.setEmail(request.getEmail());
        clientToUpdate.setNote(request.getNote());

        clientRepository.save(clientToUpdate);

        return clientToUpdate;
    }

    @DeleteMapping("/clients/{id}")
    public ResponseEntity<?> deleteClient(@PathVariable("id") Long id) {
        if(! clientRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "сервіса не виявлено)");
        }
        clientRepository.deleteById(id);

        return ResponseEntity.ok("Cервіс успішно видалено");
    }

}
