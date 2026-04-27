package com.example.nails_studio.application.usecase.studios.query;

import com.example.nails_studio.application.query.studios.GetAllStudiosQuery;
import com.example.nails_studio.application.query.studios.handler.GetAllStudiosQueryHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeStudioRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GetAllStudiosQueryHandlerTest {

    private FakeStudioRepository studioRepository;
    private DomainFactory domainFactory;
    private GetAllStudiosQueryHandler getAllStudiosQueryHandler;

    @BeforeEach
    void setUp() {
        studioRepository = new FakeStudioRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        getAllStudiosQueryHandler = new GetAllStudiosQueryHandler(studioRepository);
    }

    @Test
    void handle_studiosExist_returnsAllStudios() {
        studioRepository.save(domainFactory.createStudio(null, "123 Main St", "9 AM - 6 PM", "555-123-4567"));
        studioRepository.save(domainFactory.createStudio(null, "456 Oak Ave", "10 AM - 7 PM", "555-987-6543"));

        GetAllStudiosQuery query = new GetAllStudiosQuery();
        List<Studio> studios = getAllStudiosQueryHandler.handle(query);

        assertEquals(2, studios.size());
    }

    @Test
    void handle_noStudios_returnsEmptyList() {
        GetAllStudiosQuery query = new GetAllStudiosQuery();
        List<Studio> studios = getAllStudiosQueryHandler.handle(query);
        assertTrue(studios.isEmpty());
    }
}
