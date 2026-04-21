package com.example.nails_studio.application.usecase.studios;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeStudioRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UpdateStudioUseCaseTest {

    private FakeStudioRepository studioRepository;
    private DomainFactory domainFactory;
    private UpdateStudioUseCase updateStudioUseCase;

    @BeforeEach
    void setUp() {
        studioRepository = new FakeStudioRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        updateStudioUseCase = new UpdateStudioUseCase(studioRepository);
    }

    @Test
    void updateStudio_existingStudio_updatesAndReturnsStudio() {
        Studio originalStudio = domainFactory.createStudio(null, "123 Main St", "9 AM - 6 PM", "555-123-4567");
        studioRepository.save(originalStudio);

        originalStudio.setAddress("456 New St");
        originalStudio.setWorkingHours("8 AM - 5 PM");

        Studio updatedStudio = updateStudioUseCase.updateStudio(originalStudio);

        assertNotNull(updatedStudio);
        assertEquals(originalStudio.getId(), updatedStudio.getId());
        assertEquals("456 New St", updatedStudio.getAddress());
        assertEquals("8 AM - 5 PM", updatedStudio.getWorkingHours());

        Studio foundStudio = studioRepository.findById(originalStudio.getId()).orElse(null);
        assertNotNull(foundStudio);
        assertEquals("456 New St", foundStudio.getAddress());
        assertEquals("8 AM - 5 PM", foundStudio.getWorkingHours());
    }

    @Test
    void updateStudio_nonExistingStudio_createsNewStudio() {
        Studio newStudio = new Studio(null, "789 New Rd", "10 AM - 4 PM", "555-999-8888");

        Studio savedStudio = updateStudioUseCase.updateStudio(newStudio);

        assertNotNull(savedStudio);
        assertNotNull(savedStudio.getId());
        assertEquals("789 New Rd", savedStudio.getAddress());

        Studio foundStudio = studioRepository.findById(savedStudio.getId()).orElse(null);
        assertNotNull(foundStudio);
        assertEquals("789 New Rd", foundStudio.getAddress());
    }
}
