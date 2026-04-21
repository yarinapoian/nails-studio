package com.example.nails_studio.application.usecase.services;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GetServiceUseCaseTest {

    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private GetServiceUseCase getServiceUseCase;

    @BeforeEach
    void setUp() {
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        getServiceUseCase = new GetServiceUseCase(serviceRepository);
    }

    @Test
    void getServiceById_serviceExists_returnsService() {
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);

        Optional<Service> foundService = getServiceUseCase.getServiceById(service.getId());

        assertTrue(foundService.isPresent());
        assertEquals(service.getId(), foundService.get().getId());
    }

    @Test
    void getServiceById_serviceDoesNotExist_returnsEmptyOptional() {
        Optional<Service> foundService = getServiceUseCase.getServiceById(99L);
        assertFalse(foundService.isPresent());
    }

    @Test
    void getAllServices_servicesExist_returnsAllServices() {
        serviceRepository.save(domainFactory.createService(null, "Manicure", 25.0, 5.0, 60));
        serviceRepository.save(domainFactory.createService(null, "Pedicure", 30.0, 7.0, 90));

        List<Service> services = getServiceUseCase.getAllServices();

        assertEquals(2, services.size());
    }

    @Test
    void getAllServices_noServices_returnsEmptyList() {
        List<Service> services = getServiceUseCase.getAllServices();
        assertTrue(services.isEmpty());
    }
}
