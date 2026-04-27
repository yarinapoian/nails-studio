package com.example.nails_studio.application.usecase.studios.command;

import com.example.nails_studio.application.command.studios.CreateStudioCommand;
import com.example.nails_studio.application.command.studios.handler.CreateStudioCommandHandler;
import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeStudioRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreateStudioCommandHandlerTest {

    private FakeStudioRepository studioRepository;
    private DomainFactory domainFactory;
    private CreateStudioCommandHandler createStudioCommandHandler;

    @BeforeEach
    void setUp() {
        studioRepository = new FakeStudioRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        createStudioCommandHandler = new CreateStudioCommandHandler(studioRepository, domainFactory);
    }

    @Test
    void handle_validData_returnsSavedStudio() {
        String address = "123 Test St";
        String workingHours = "9 AM - 5 PM";
        String phoneNumber = "111-222-3333";
        CreateStudioCommand command = new CreateStudioCommand(address, workingHours, phoneNumber);

        Studio createdStudio = createStudioCommandHandler.handle(command);

        assertNotNull(createdStudio);
        assertNotNull(createdStudio.getId());
        assertEquals(address, createdStudio.getAddress());

        Studio foundStudio = studioRepository.findById(createdStudio.getId()).orElse(null);
        assertNotNull(foundStudio);
        assertEquals(createdStudio.getId(), foundStudio.getId());
    }

    @Test
    void handle_invalidAddress_throwsIllegalArgumentException() {
        String address = "";
        String workingHours = "9 AM - 5 PM";
        String phoneNumber = "111-222-3333";
        CreateStudioCommand command = new CreateStudioCommand(address, workingHours, phoneNumber);

        assertThrows(DomainException.class, () -> {
            createStudioCommandHandler.handle(command);
        });
    }
}
