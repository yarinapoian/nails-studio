package com.example.nails_studio.application.usecase.services;

import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.ServiceRepository;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@org.springframework.stereotype.Service
public class GetServiceUseCase {

    private final ServiceRepository serviceRepository;

    public Optional<Service> getServiceById(Long id) {
        return serviceRepository.findById(id);
    }

    public List<Service> getAllServices() {
        return serviceRepository.findAll();
    }
}
