package com.example.nails_studio.application.usecase.services.query;

import com.example.nails_studio.application.query.services.GetServiceByIdQuery;
import com.example.nails_studio.application.query.services.handler.GetServiceByIdQueryHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GetServiceByIdQueryHandlerTest {

    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private GetServiceByIdQueryHandler getServiceByIdQueryHandler;

    @BeforeEach
    void setUp() {
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        getServiceByIdQueryHandler = new GetServiceByIdQueryHandler(serviceRepository);
    }

    @Test
    void handle_serviceExists_returnsService() {
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);

        GetServiceByIdQuery query = new GetServiceByIdQuery(service.getId());
        Optional<Service> foundService = getServiceByIdQueryHandler.handle(query);

        assertTrue(foundService.isPresent());
        assertEquals(service.getId(), foundService.get().getId());
    }

    @Test
    void handle_serviceDoesNotExist_returnsEmptyOptional() {
        GetServiceByIdQuery query = new GetServiceByIdQuery(99L);
        Optional<Service> foundService = getServiceByIdQueryHandler.handle(query);
        assertFalse(foundService.isPresent());
    }
}
