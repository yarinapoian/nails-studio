package com.example.nails_studio.application.usecase.studios;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeStudioRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GetStudioUseCaseTest {

    private FakeStudioRepository studioRepository;
    private DomainFactory domainFactory;
    private GetStudioUseCase getStudioUseCase;

    @BeforeEach
    void setUp() {
        studioRepository = new FakeStudioRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        getStudioUseCase = new GetStudioUseCase(studioRepository);
    }

    @Test
    void getStudioById_studioExists_returnsStudio() {
        Studio studio = domainFactory.createStudio(null, "123 Main St", "9 AM - 6 PM", "555-123-4567");
        studioRepository.save(studio);

        Optional<Studio> foundStudio = getStudioUseCase.getStudioById(studio.getId());

        assertTrue(foundStudio.isPresent());
        assertEquals(studio.getId(), foundStudio.get().getId());
    }

    @Test
    void getStudioById_studioDoesNotExist_returnsEmptyOptional() {
        Optional<Studio> foundStudio = getStudioUseCase.getStudioById(99L);
        assertFalse(foundStudio.isPresent());
    }

    @Test
    void getAllStudios_studiosExist_returnsAllStudios() {
        studioRepository.save(domainFactory.createStudio(null, "123 Main St", "9 AM - 6 PM", "555-123-4567"));
        studioRepository.save(domainFactory.createStudio(null, "456 Oak Ave", "10 AM - 7 PM", "555-987-6543"));

        List<Studio> studios = getStudioUseCase.getAllStudios();

        assertEquals(2, studios.size());
    }

    @Test
    void getAllStudios_noStudios_returnsEmptyList() {
        List<Studio> studios = getStudioUseCase.getAllStudios();
        assertTrue(studios.isEmpty());
    }
}
