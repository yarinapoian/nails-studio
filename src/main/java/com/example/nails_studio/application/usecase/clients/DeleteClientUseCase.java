package com.example.nails_studio.application.usecase.clients;

import com.example.nails_studio.domain.repository.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class DeleteClientUseCase {

    private final ClientRepository clientRepository;

    public void deleteClientById(Long id) {
        clientRepository.deleteById(id);
    }
}
