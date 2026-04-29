package com.example.nails_studio.domain.repository;

import com.example.nails_studio.modules.appointment.domain.model.Service;
import com.example.nails_studio.modules.appointment.domain.repository.ServiceRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class FakeServiceRepository implements ServiceRepository {

    private final List<Service> services = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(0);

    @Override
    public Optional<Service> findById(Long id) {
        return services.stream().filter(service -> service.getId().equals(id)).findFirst();
    }

    @Override
    public List<Service> findAll() {
        return new ArrayList<>(services);
    }

    @Override
    public Service save(Service service) {
        if (service.getId() == null) {
            service.setId(idCounter.incrementAndGet());
        } else {
            services.removeIf(s -> s.getId().equals(service.getId()));
        }
        services.add(service);
        return service;
    }

    @Override
    public void deleteById(Long id) {
        services.removeIf(service -> service.getId().equals(id));
    }

    public void clear() {
        services.clear();
        idCounter.set(0);
    }
}
