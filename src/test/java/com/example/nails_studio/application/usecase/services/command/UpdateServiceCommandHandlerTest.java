package com.example.nails_studio.application.usecase.services.command;

import com.example.nails_studio.application.command.services.UpdateServiceCommand;
import com.example.nails_studio.application.command.services.handler.UpdateServiceCommandHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class UpdateServiceCommandHandlerTest {

    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private UpdateServiceCommandHandler updateServiceCommandHandler;

    @BeforeEach
    void setUp() {
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        updateServiceCommandHandler = new UpdateServiceCommandHandler(serviceRepository);
    }

    @Test
    void handle_existingService_updatesAndReturnsService() {
        Service originalService = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(originalService);

        String updatedName = "Manicure with Gel";
        double updatedCost = 35.0;
        UpdateServiceCommand command = new UpdateServiceCommand(
                originalService.getId(),
                updatedName,
                updatedCost,
                originalService.getCostOfMaterials(),
                originalService.getWorkTime()
        );

        Service updatedService = updateServiceCommandHandler.handle(command);

        assertNotNull(updatedService);
        assertEquals(originalService.getId(), updatedService.getId());
        assertEquals(updatedName, updatedService.getName());
        assertEquals(updatedCost, updatedService.getCost());

        Service foundService = serviceRepository.findById(originalService.getId()).orElse(null);
        assertNotNull(foundService);
        assertEquals(updatedName, foundService.getName());
        assertEquals(updatedCost, foundService.getCost());
    }

    @Test
    void handle_nonExistingService_throwsNoSuchElementException() {
        UpdateServiceCommand command = new UpdateServiceCommand(
                99L,
                "Non Existent Service",
                100.0,
                20.0,
                180
        );

        assertThrows(NoSuchElementException.class, () -> {
            updateServiceCommandHandler.handle(command);
        });
    }
}
