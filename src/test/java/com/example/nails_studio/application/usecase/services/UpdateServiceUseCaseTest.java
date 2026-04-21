package com.example.nails_studio.application.usecase.services;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UpdateServiceUseCaseTest {

    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private UpdateServiceUseCase updateServiceUseCase;

    @BeforeEach
    void setUp() {
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        updateServiceUseCase = new UpdateServiceUseCase(serviceRepository);
    }

    @Test
    void updateService_existingService_updatesAndReturnsService() {
        Service originalService = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(originalService);

        originalService.setName("Manicure with Gel");
        originalService.setCost(35.0);

        Service updatedService = updateServiceUseCase.updateService(originalService);

        assertNotNull(updatedService);
        assertEquals(originalService.getId(), updatedService.getId());
        assertEquals("Manicure with Gel", updatedService.getName());
        assertEquals(35.0, updatedService.getCost());

        Service foundService = serviceRepository.findById(originalService.getId()).orElse(null);
        assertNotNull(foundService);
        assertEquals("Manicure with Gel", foundService.getName());
        assertEquals(35.0, foundService.getCost());
    }

    @Test
    void updateService_nonExistingService_createsNewService() {
        Service newService = new Service(null, "New Service", 100.0, 20.0, 180);

        Service savedService = updateServiceUseCase.updateService(newService);

        assertNotNull(savedService);
        assertNotNull(savedService.getId());
        assertEquals("New Service", savedService.getName());

        Service foundService = serviceRepository.findById(savedService.getId()).orElse(null);
        assertNotNull(foundService);
        assertEquals("New Service", foundService.getName());
    }
}
