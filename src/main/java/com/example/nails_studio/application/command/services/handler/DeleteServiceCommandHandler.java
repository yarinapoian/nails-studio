package com.example.nails_studio.application.command.services.handler;

import com.example.nails_studio.application.command.services.DeleteServiceCommand;
import com.example.nails_studio.domain.repository.ServiceRepository;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
public class DeleteServiceCommandHandler {

    private final ServiceRepository serviceRepository;

    public DeleteServiceCommandHandler(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public void handle(DeleteServiceCommand command) {
        if (serviceRepository.findById(command.getId()).isEmpty()) {
            throw new NoSuchElementException("Service not found with ID: " + command.getId());
        }
        serviceRepository.deleteById(command.getId());
    }
}
