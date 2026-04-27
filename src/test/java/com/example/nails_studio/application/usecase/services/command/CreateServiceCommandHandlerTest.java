package com.example.nails_studio.application.usecase.services.command;

import com.example.nails_studio.application.command.services.CreateServiceCommand;
import com.example.nails_studio.application.command.services.handler.CreateServiceCommandHandler;
import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreateServiceCommandHandlerTest {

    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private CreateServiceCommandHandler createServiceCommandHandler;

    @BeforeEach
    void setUp() {
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        createServiceCommandHandler = new CreateServiceCommandHandler(serviceRepository, domainFactory);
    }

    @Test
    void handle_validData_returnsSavedService() {
        String name = "Test Service";
        double cost = 50.0;
        double costOfMaterials = 10.0;
        int workTime = 90;
        CreateServiceCommand command = new CreateServiceCommand(name, cost, costOfMaterials, workTime);

        Service createdService = createServiceCommandHandler.handle(command);

        assertNotNull(createdService);
        assertNotNull(createdService.getId());
        assertEquals(name, createdService.getName());
        assertEquals(cost, createdService.getCost());

        Service foundService = serviceRepository.findById(createdService.getId()).orElse(null);
        assertNotNull(foundService);
        assertEquals(createdService.getId(), foundService.getId());
    }

    @Test
    void handle_invalidName_throwsIllegalArgumentException() {
        String name = "";
        double cost = 50.0;
        double costOfMaterials = 10.0;
        int workTime = 90;
        CreateServiceCommand command = new CreateServiceCommand(name, cost, costOfMaterials, workTime);

        assertThrows(DomainException.class, () -> {
            createServiceCommandHandler.handle(command);
        });
    }

    @Test
    void handle_invalidCost_throwsIllegalArgumentException() {
        String name = "Test Service";
        double cost = -50.0;
        double costOfMaterials = 10.0;
        int workTime = 90;
        CreateServiceCommand command = new CreateServiceCommand(name, cost, costOfMaterials, workTime);

        assertThrows(DomainException.class, () -> {
            createServiceCommandHandler.handle(command);
        });
    }
}
