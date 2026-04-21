package com.example.nails_studio.application.usecase.services;

import com.example.nails_studio.domain.repository.ServiceRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@org.springframework.stereotype.Service
public class DeleteServiceUseCase {

    private final ServiceRepository serviceRepository;

    public void deleteServiceById(Long id) {
        serviceRepository.deleteById(id);
    }
}
