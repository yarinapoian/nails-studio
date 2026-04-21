package com.example.nails_studio.application.usecase.services;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreateServiceUseCaseTest {

    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private CreateServiceUseCase createServiceUseCase;

    @BeforeEach
    void setUp() {
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        createServiceUseCase = new CreateServiceUseCase(serviceRepository, domainFactory);
    }

    @Test
    void createService_validData_returnsSavedService() {
        String name = "Test Service";
        double cost = 50.0;
        double costOfMaterials = 10.0;
        int workTime = 90;

        Service createdService = createServiceUseCase.createService(name, cost, costOfMaterials, workTime);

        assertNotNull(createdService);
        assertNotNull(createdService.getId());
        assertEquals(name, createdService.getName());
        assertEquals(cost, createdService.getCost());

        Service foundService = serviceRepository.findById(createdService.getId()).orElse(null);
        assertNotNull(foundService);
        assertEquals(createdService.getId(), foundService.getId());
    }

    @Test
    void createService_invalidName_throwsDomainException() {
        String name = "";
        double cost = 50.0;
        double costOfMaterials = 10.0;
        int workTime = 90;

        assertThrows(com.example.nails_studio.domain.exception.DomainException.class, () -> {
            createServiceUseCase.createService(name, cost, costOfMaterials, workTime);
        });
    }

    @Test
    void createService_invalidCost_throwsDomainException() {
        String name = "Test Service";
        double cost = -50.0;
        double costOfMaterials = 10.0;
        int workTime = 90;

        assertThrows(com.example.nails_studio.domain.exception.DomainException.class, () -> {
            createServiceUseCase.createService(name, cost, costOfMaterials, workTime);
        });
    }
}
