package com.example.nails_studio.application.command.services.handler;

import com.example.nails_studio.application.command.services.UpdateServiceCommand;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.ServiceRepository;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
public class UpdateServiceCommandHandler {

    private final ServiceRepository serviceRepository;

    public UpdateServiceCommandHandler(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public Service handle(UpdateServiceCommand command) {
        Service existingService = serviceRepository.findById(command.getId())
                .orElseThrow(() -> new NoSuchElementException("Service not found with ID: " + command.getId()));

        existingService.setName(command.getName());
        existingService.setCost(command.getCost());
        existingService.setCostOfMaterials(command.getCostOfMaterials());
        existingService.setWorkTime(command.getWorkTime());

        return serviceRepository.save(existingService);
    }
}
