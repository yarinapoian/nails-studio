package com.example.nails_studio.application.command.services.handler;

import com.example.nails_studio.application.command.services.CreateServiceCommand;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.ServiceRepository;
import com.example.nails_studio.domain.factory.DomainFactory;
import org.springframework.stereotype.Component;

@Component
public class CreateServiceCommandHandler {

    private final ServiceRepository serviceRepository;
    private final DomainFactory domainFactory;

    public CreateServiceCommandHandler(ServiceRepository serviceRepository, DomainFactory domainFactory) {
        this.serviceRepository = serviceRepository;
        this.domainFactory = domainFactory;
    }

    public Service handle(CreateServiceCommand command) {
        Service service = domainFactory.createService(
                null,
                command.getName(),
                command.getCost(),
                command.getCostOfMaterials(),
                command.getWorkTime()
        );

        return serviceRepository.save(service);
    }
}
