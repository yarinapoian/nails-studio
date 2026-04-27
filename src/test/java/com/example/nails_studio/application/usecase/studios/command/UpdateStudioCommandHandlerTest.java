package com.example.nails_studio.application.usecase.studios.command;

import com.example.nails_studio.application.command.studios.UpdateStudioCommand;
import com.example.nails_studio.application.command.studios.handler.UpdateStudioCommandHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeStudioRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class UpdateStudioCommandHandlerTest {

    private FakeStudioRepository studioRepository;
    private DomainFactory domainFactory;
    private UpdateStudioCommandHandler updateStudioCommandHandler;

    @BeforeEach
    void setUp() {
        studioRepository = new FakeStudioRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        updateStudioCommandHandler = new UpdateStudioCommandHandler(studioRepository);
    }

    @Test
    void handle_existingStudio_updatesAndReturnsStudio() {
        Studio originalStudio = domainFactory.createStudio(null, "123 Main St", "9 AM - 6 PM", "555-123-4567");
        studioRepository.save(originalStudio);

        String updatedAddress = "456 New St";
        String updatedWorkingHours = "8 AM - 5 PM";
        UpdateStudioCommand command = new UpdateStudioCommand(
                originalStudio.getId(),
                updatedAddress,
                updatedWorkingHours,
                originalStudio.getPhoneNumber()
        );

        Studio updatedStudio = updateStudioCommandHandler.handle(command);

        assertNotNull(updatedStudio);
        assertEquals(originalStudio.getId(), updatedStudio.getId());
        assertEquals(updatedAddress, updatedStudio.getAddress());
        assertEquals(updatedWorkingHours, updatedStudio.getWorkingHours());

        Studio foundStudio = studioRepository.findById(originalStudio.getId()).orElse(null);
        assertNotNull(foundStudio);
        assertEquals(updatedAddress, foundStudio.getAddress());
        assertEquals(updatedWorkingHours, foundStudio.getWorkingHours());
    }

    @Test
    void handle_nonExistingStudio_throwsNoSuchElementException() {
        UpdateStudioCommand command = new UpdateStudioCommand(
                99L,
                "789 New Rd",
                "10 AM - 4 PM",
                "555-999-8888"
        );

        assertThrows(NoSuchElementException.class, () -> {
            updateStudioCommandHandler.handle(command);
        });
    }
}
