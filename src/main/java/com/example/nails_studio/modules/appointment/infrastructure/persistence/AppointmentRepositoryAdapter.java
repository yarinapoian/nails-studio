package com.example.nails_studio.modules.appointment.infrastructure.persistence;

import com.example.nails_studio.modules.appointment.domain.model.Appointment;
import com.example.nails_studio.modules.appointment.domain.model.ClientReference;
import com.example.nails_studio.modules.appointment.domain.repository.AppointmentRepository;
import com.example.nails_studio.modules.appointment.domain.enums.AppointmentStatus;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class AppointmentRepositoryAdapter implements AppointmentRepository {
    private final AppointmentJpaRepository jpaRepository;

    public AppointmentRepositoryAdapter(AppointmentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Appointment save(Appointment appointment) {
        AppointmentJpaEntity entity = new AppointmentJpaEntity(
            appointment.getId(),
            appointment.getClientReference().getClientId(),
            appointment.getService().getId(),
            appointment.getDateTime().toString(),
            appointment.getResponse(),
            appointment.getStatus()
        );
        AppointmentJpaEntity saved = jpaRepository.save(entity);
        return toDomain(saved, appointment.getService());
    }

    @Override
    public Optional<Appointment> findById(Long id) {
        return jpaRepository.findById(id).map(entity -> {
            ClientReference ref = new ClientReference(entity.getClientId());
            return new Appointment(entity.getId(), ref, null, null, entity.getResponse(), entity.getStatus());
        });
    }

    @Override
    public List<Appointment> findAll() {
        return jpaRepository.findAll().stream()
            .map(entity -> {
                ClientReference ref = new ClientReference(entity.getClientId());
                return new Appointment(entity.getId(), ref, null, null, entity.getResponse(), entity.getStatus());
            })
            .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    private Appointment toDomain(AppointmentJpaEntity entity, com.example.nails_studio.modules.appointment.domain.model.Service service) {
        ClientReference ref = new ClientReference(entity.getClientId());
        return new Appointment(entity.getId(), ref, service, null, entity.getResponse(), entity.getStatus());
    }
}

