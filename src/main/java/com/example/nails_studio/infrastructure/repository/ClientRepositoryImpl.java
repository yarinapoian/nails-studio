package com.example.nails_studio.infrastructure.repository;

import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.repository.ClientRepository;
import com.example.nails_studio.infrastructure.models.ClientEntity;
import com.example.nails_studio.infrastructure.mapper.ClientMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ClientRepositoryImpl implements ClientRepository {

    private final JpaClientRepository jpaClientRepository;
    private final ClientMapper clientMapper;

    public ClientRepositoryImpl(JpaClientRepository jpaClientRepository, ClientMapper clientMapper) {
        this.jpaClientRepository = jpaClientRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    public Optional<Client> findById(Long id) {
        return jpaClientRepository.findById(id).map(clientMapper::toDomain);
    }

    @Override
    public List<Client> findAll() {
        return jpaClientRepository.findAll().stream()
                .map(clientMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Client save(Client client) {
        ClientEntity clientEntity = clientMapper.toEntity(client);
        return clientMapper.toDomain(jpaClientRepository.save(clientEntity));
    }

    @Override
    public void deleteById(Long id) {
        jpaClientRepository.deleteById(id);
    }

    @Override
    public Optional<Client> findByEmail(String email) {
        return jpaClientRepository.findByEmail(email).map(clientMapper::toDomain);
    }
}
