package com.example.nails_studio.application.usecase.services.query;

import com.example.nails_studio.application.query.services.GetAllServicesQuery;
import com.example.nails_studio.application.query.services.handler.GetAllServicesQueryHandler;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GetAllServicesQueryHandlerTest {

    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private GetAllServicesQueryHandler getAllServicesQueryHandler;

    @BeforeEach
    void setUp() {
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        getAllServicesQueryHandler = new GetAllServicesQueryHandler(serviceRepository);
    }

    @Test
    void handle_servicesExist_returnsAllServices() {
        serviceRepository.save(domainFactory.createService(null, "Manicure", 25.0, 5.0, 60));
        serviceRepository.save(domainFactory.createService(null, "Pedicure", 30.0, 7.0, 90));

        GetAllServicesQuery query = new GetAllServicesQuery();
        List<Service> services = getAllServicesQueryHandler.handle(query);

        assertEquals(2, services.size());
    }

    @Test
    void handle_noServices_returnsEmptyList() {
        GetAllServicesQuery query = new GetAllServicesQuery();
        List<Service> services = getAllServicesQueryHandler.handle(query);
        assertTrue(services.isEmpty());
    }
}
