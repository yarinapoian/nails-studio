package com.example.nails_studio.application.usecase.services.command;

import com.example.nails_studio.application.command.services.DeleteServiceCommand;
import com.example.nails_studio.application.command.services.handler.DeleteServiceCommandHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class DeleteServiceCommandHandlerTest {

    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private DeleteServiceCommandHandler deleteServiceCommandHandler;

    @BeforeEach
    void setUp() {
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        deleteServiceCommandHandler = new DeleteServiceCommandHandler(serviceRepository);
    }

    @Test
    void handle_serviceExists_serviceIsDeleted() {
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);

        assertTrue(serviceRepository.findById(service.getId()).isPresent());

        DeleteServiceCommand command = new DeleteServiceCommand(service.getId());
        deleteServiceCommandHandler.handle(command);

        assertFalse(serviceRepository.findById(service.getId()).isPresent());
    }

    @Test
    void handle_serviceDoesNotExist_throwsNoSuchElementException() {
        DeleteServiceCommand command = new DeleteServiceCommand(99L);
        assertThrows(NoSuchElementException.class, () -> deleteServiceCommandHandler.handle(command));
    }
}
