package com.example.nails_studio.modules.client.domain.repository;

import com.example.nails_studio.modules.client.domain.model.Client;
import java.util.Optional;
import java.util.List;

public interface ClientRepository {
    Client save(Client client);
    Optional<Client> findById(Long id);
    Optional<Client> findByEmail(String email);
    List<Client> findAll();
    void deleteById(Long id);
}

