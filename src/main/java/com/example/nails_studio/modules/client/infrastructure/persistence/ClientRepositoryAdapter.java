package com.example.nails_studio.modules.client.infrastructure.persistence;

import com.example.nails_studio.modules.client.domain.model.Client;
import com.example.nails_studio.modules.client.domain.repository.ClientRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class ClientRepositoryAdapter implements ClientRepository {
    private final ClientJpaRepository jpaRepository;

    public ClientRepositoryAdapter(ClientJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Client save(Client client) {
        ClientJpaEntity entity = new ClientJpaEntity(
            client.getId(),
            client.getFullName(),
            client.getPhoneNumber(),
            client.getEmail(),
            client.getNote()
        );
        ClientJpaEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Client> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Client> findByEmail(String email) {
        return jpaRepository.findByEmail(email).map(this::toDomain);
    }

    @Override
    public List<Client> findAll() {
        return jpaRepository.findAll().stream()
            .map(this::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    private Client toDomain(ClientJpaEntity entity) {
        return new Client(
            entity.getId(),
            entity.getFullName(),
            entity.getPhoneNumber(),
            entity.getEmail(),
            entity.getNote()
        );
    }
}

