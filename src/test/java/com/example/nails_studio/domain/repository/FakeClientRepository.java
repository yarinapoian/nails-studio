package com.example.nails_studio.domain.repository;

import com.example.nails_studio.modules.client.domain.model.Client;
import com.example.nails_studio.modules.client.domain.repository.ClientRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class FakeClientRepository implements ClientRepository {

    private final List<Client> clients = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(0);

    @Override
    public Optional<Client> findById(Long id) {
        return clients.stream().filter(client -> client.getId().equals(id)).findFirst();
    }

    @Override
    public List<Client> findAll() {
        return new ArrayList<>(clients);
    }

    @Override
    public Client save(Client client) {
        if (client.getId() == null) {
            client.setId(idCounter.incrementAndGet());
        } else {
            clients.removeIf(c -> c.getId().equals(client.getId()));
        }
        clients.add(client);
        return client;
    }

    @Override
    public void deleteById(Long id) {
        clients.removeIf(client -> client.getId().equals(id));
    }

    @Override
    public Optional<Client> findByEmail(String email) {
        return clients.stream().filter(client -> client.getEmail().equals(email)).findFirst();
    }

    public void clear() {
        clients.clear();
        idCounter.set(0);
    }
}
