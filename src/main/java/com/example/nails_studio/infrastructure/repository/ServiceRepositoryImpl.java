package com.example.nails_studio.infrastructure.repository;

import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.ServiceRepository;
import com.example.nails_studio.infrastructure.models.ServiceEntity;
import com.example.nails_studio.infrastructure.mapper.ServiceMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ServiceRepositoryImpl implements ServiceRepository {

    private final JpaServiceRepository jpaServiceRepository;
    private final ServiceMapper serviceMapper;

    public ServiceRepositoryImpl(JpaServiceRepository jpaServiceRepository, ServiceMapper serviceMapper) {
        this.jpaServiceRepository = jpaServiceRepository;
        this.serviceMapper = serviceMapper;
    }

    @Override
    public Optional<Service> findById(Long id) {
        return jpaServiceRepository.findById(id).map(serviceMapper::toDomain);
    }

    @Override
    public List<Service> findAll() {
        return jpaServiceRepository.findAll().stream()
                .map(serviceMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Service save(Service service) {
        ServiceEntity serviceEntity = serviceMapper.toEntity(service);
        return serviceMapper.toDomain(jpaServiceRepository.save(serviceEntity));
    }

    @Override
    public void deleteById(Long id) {
        jpaServiceRepository.deleteById(id);
    }
}
