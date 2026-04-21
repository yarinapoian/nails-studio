package com.example.nails_studio.application.usecase.services;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeleteServiceUseCaseTest {

    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private DeleteServiceUseCase deleteServiceUseCase;

    @BeforeEach
    void setUp() {
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        deleteServiceUseCase = new DeleteServiceUseCase(serviceRepository);
    }

    @Test
    void deleteServiceById_serviceExists_serviceIsDeleted() {
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);

        assertTrue(serviceRepository.findById(service.getId()).isPresent());

        deleteServiceUseCase.deleteServiceById(service.getId());

        assertFalse(serviceRepository.findById(service.getId()).isPresent());
    }

    @Test
    void deleteServiceById_serviceDoesNotExist_noError() {
        assertDoesNotThrow(() -> deleteServiceUseCase.deleteServiceById(99L));
    }
}
