package com.example.nails_studio.domain.repository;

import com.example.nails_studio.domain.model.Client;

import java.util.List;
import java.util.Optional;

public interface ClientRepository {
    Optional<Client> findById(Long id);
    List<Client> findAll();
    Client save(Client client);
    void deleteById(Long id);
    Optional<Client> findByEmail(String email);
}
