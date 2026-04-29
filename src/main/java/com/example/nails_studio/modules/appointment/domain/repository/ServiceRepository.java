package com.example.nails_studio.modules.appointment.domain.repository;

import com.example.nails_studio.modules.appointment.domain.model.Service;
import java.util.Optional;
import java.util.List;

public interface ServiceRepository {
    Service save(Service service);
    Optional<Service> findById(Long id);
    List<Service> findAll();
    void deleteById(Long id);
}

