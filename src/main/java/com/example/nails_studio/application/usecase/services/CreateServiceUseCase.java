package com.example.nails_studio.application.usecase.services;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.ServiceRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@org.springframework.stereotype.Service
public class CreateServiceUseCase {

    private final ServiceRepository serviceRepository;
    private final DomainFactory domainFactory;

    public Service createService(String name, double cost, double costOfMaterials, int workTime) {
        Service service = domainFactory.createService(null, name, cost, costOfMaterials, workTime);
        return serviceRepository.save(service);
    }
}
