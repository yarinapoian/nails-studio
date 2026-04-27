package com.example.nails_studio.application.usecase.studios.query;

import com.example.nails_studio.application.query.studios.GetStudioByIdQuery;
import com.example.nails_studio.application.query.studios.handler.GetStudioByIdQueryHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeStudioRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GetStudioByIdQueryHandlerTest {

    private FakeStudioRepository studioRepository;
    private DomainFactory domainFactory;
    private GetStudioByIdQueryHandler getStudioByIdQueryHandler;

    @BeforeEach
    void setUp() {
        studioRepository = new FakeStudioRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        getStudioByIdQueryHandler = new GetStudioByIdQueryHandler(studioRepository);
    }

    @Test
    void handle_studioExists_returnsStudio() {
        Studio studio = domainFactory.createStudio(null, "123 Main St", "9 AM - 6 PM", "555-123-4567");
        studioRepository.save(studio);

        GetStudioByIdQuery query = new GetStudioByIdQuery(studio.getId());
        Optional<Studio> foundStudio = getStudioByIdQueryHandler.handle(query);

        assertTrue(foundStudio.isPresent());
        assertEquals(studio.getId(), foundStudio.get().getId());
    }

    @Test
    void handle_studioDoesNotExist_returnsEmptyOptional() {
        GetStudioByIdQuery query = new GetStudioByIdQuery(99L);
        Optional<Studio> foundStudio = getStudioByIdQueryHandler.handle(query);
        assertFalse(foundStudio.isPresent());
    }
}
