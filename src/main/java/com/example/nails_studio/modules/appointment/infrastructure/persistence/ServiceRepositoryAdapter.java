package com.example.nails_studio.modules.appointment.infrastructure.persistence;

import com.example.nails_studio.modules.appointment.domain.model.Service;
import com.example.nails_studio.modules.appointment.domain.repository.ServiceRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class ServiceRepositoryAdapter implements ServiceRepository {
    private final ServiceJpaRepository jpaRepository;

    public ServiceRepositoryAdapter(ServiceJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Service save(Service service) {
        ServiceJpaEntity entity = new ServiceJpaEntity(
            service.getId(),
            service.getName(),
            service.getPrice(),
            service.getDuration()
        );
        ServiceJpaEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Service> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Service> findAll() {
        return jpaRepository.findAll().stream()
            .map(this::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    private Service toDomain(ServiceJpaEntity entity) {
        return new Service(
            entity.getId(),
            entity.getName(),
            entity.getPrice(),
            entity.getDuration()
        );
    }
}

@Repository
class StudioRepositoryAdapter implements com.example.nails_studio.modules.appointment.domain.repository.StudioRepository {
    private final StudioJpaRepository jpaRepository;

    StudioRepositoryAdapter(StudioJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public com.example.nails_studio.modules.appointment.domain.model.Studio save(com.example.nails_studio.modules.appointment.domain.model.Studio studio) {
        StudioJpaEntity entity = new StudioJpaEntity(
            studio.getId(),
            studio.getName(),
            studio.getAddress(),
            studio.getPhoneNumber()
        );
        StudioJpaEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<com.example.nails_studio.modules.appointment.domain.model.Studio> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<com.example.nails_studio.modules.appointment.domain.model.Studio> findAll() {
        return jpaRepository.findAll().stream()
            .map(this::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    private com.example.nails_studio.modules.appointment.domain.model.Studio toDomain(StudioJpaEntity entity) {
        return new com.example.nails_studio.modules.appointment.domain.model.Studio(
            entity.getId(),
            entity.getName(),
            entity.getAddress(),
            entity.getPhoneNumber()
        );
    }
}

