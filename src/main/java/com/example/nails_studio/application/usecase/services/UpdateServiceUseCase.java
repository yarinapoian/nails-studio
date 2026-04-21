package com.example.nails_studio.application.usecase.services;

import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.ServiceRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@org.springframework.stereotype.Service
public class UpdateServiceUseCase {

    private final ServiceRepository serviceRepository;

    public Service updateService(Service service) {
        return serviceRepository.save(service);
    }
}
