package com.example.nails_studio.application.query.services.handler;

import com.example.nails_studio.application.query.services.GetAllServicesQuery;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.ServiceRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllServicesQueryHandler {

    private final ServiceRepository serviceRepository;

    public GetAllServicesQueryHandler(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public List<Service> handle(GetAllServicesQuery query) {
        return serviceRepository.findAll();
    }
}
