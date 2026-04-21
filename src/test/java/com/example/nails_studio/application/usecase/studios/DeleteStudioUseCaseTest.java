package com.example.nails_studio.application.usecase.studios;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeStudioRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeleteStudioUseCaseTest {

    private FakeStudioRepository studioRepository;
    private DomainFactory domainFactory;
    private DeleteStudioUseCase deleteStudioUseCase;

    @BeforeEach
    void setUp() {
        studioRepository = new FakeStudioRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        deleteStudioUseCase = new DeleteStudioUseCase(studioRepository);
    }

    @Test
    void deleteStudioById_studioExists_studioIsDeleted() {
        Studio studio = domainFactory.createStudio(null, "123 Main St", "9 AM - 6 PM", "555-123-4567");
        studioRepository.save(studio);

        assertTrue(studioRepository.findById(studio.getId()).isPresent());

        deleteStudioUseCase.deleteStudioById(studio.getId());

        assertFalse(studioRepository.findById(studio.getId()).isPresent());
    }

    @Test
    void deleteStudioById_studioDoesNotExist_noError() {
        assertDoesNotThrow(() -> deleteStudioUseCase.deleteStudioById(99L));
    }
}
