package com.example.nails_studio.application.query.services.handler;

import com.example.nails_studio.application.query.services.GetServiceByIdQuery;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.ServiceRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GetServiceByIdQueryHandler {

    private final ServiceRepository serviceRepository;

    public GetServiceByIdQueryHandler(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public Optional<Service> handle(GetServiceByIdQuery query) {
        return serviceRepository.findById(query.getServiceId());
    }
}
