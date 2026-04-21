package com.example.nails_studio.application.usecase.studios;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeStudioRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreateStudioUseCaseTest {

    private FakeStudioRepository studioRepository;
    private DomainFactory domainFactory;
    private CreateStudioUseCase createStudioUseCase;

    @BeforeEach
    void setUp() {
        studioRepository = new FakeStudioRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        createStudioUseCase = new CreateStudioUseCase(studioRepository, domainFactory);
    }

    @Test
    void createStudio_validData_returnsSavedStudio() {
        String address = "123 Test St";
        String workingHours = "9 AM - 5 PM";
        String phoneNumber = "111-222-3333";

        Studio createdStudio = createStudioUseCase.createStudio(address, workingHours, phoneNumber);

        assertNotNull(createdStudio);
        assertNotNull(createdStudio.getId());
        assertEquals(address, createdStudio.getAddress());

        Studio foundStudio = studioRepository.findById(createdStudio.getId()).orElse(null);
        assertNotNull(foundStudio);
        assertEquals(createdStudio.getId(), foundStudio.getId());
    }

    @Test
    void createStudio_invalidAddress_throwsDomainException() {
        String address = "";
        String workingHours = "9 AM - 5 PM";
        String phoneNumber = "111-222-3333";

        assertThrows(com.example.nails_studio.domain.exception.DomainException.class, () -> {
            createStudioUseCase.createStudio(address, workingHours, phoneNumber);
        });
    }
}
