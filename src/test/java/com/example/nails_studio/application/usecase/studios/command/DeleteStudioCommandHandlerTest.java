package com.example.nails_studio.application.usecase.studios.command;

import com.example.nails_studio.application.command.studios.DeleteStudioCommand;
import com.example.nails_studio.application.command.studios.handler.DeleteStudioCommandHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeStudioRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class DeleteStudioCommandHandlerTest {

    private FakeStudioRepository studioRepository;
    private DomainFactory domainFactory;
    private DeleteStudioCommandHandler deleteStudioCommandHandler;

    @BeforeEach
    void setUp() {
        studioRepository = new FakeStudioRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        deleteStudioCommandHandler = new DeleteStudioCommandHandler(studioRepository);
    }

    @Test
    void handle_studioExists_studioIsDeleted() {
        Studio studio = domainFactory.createStudio(null, "123 Main St", "9 AM - 6 PM", "555-123-4567");
        studioRepository.save(studio);

        assertTrue(studioRepository.findById(studio.getId()).isPresent());

        DeleteStudioCommand command = new DeleteStudioCommand(studio.getId());
        deleteStudioCommandHandler.handle(command);

        assertFalse(studioRepository.findById(studio.getId()).isPresent());
    }

    @Test
    void handle_studioDoesNotExist_throwsNoSuchElementException() {
        DeleteStudioCommand command = new DeleteStudioCommand(99L);
        assertThrows(NoSuchElementException.class, () -> deleteStudioCommandHandler.handle(command));
    }
}
