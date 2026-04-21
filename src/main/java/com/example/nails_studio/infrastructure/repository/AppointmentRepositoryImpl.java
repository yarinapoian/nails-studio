package com.example.nails_studio.infrastructure.repository;

import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.repository.AppointmentRepository;
import com.example.nails_studio.infrastructure.models.AppointmentEntity;
import com.example.nails_studio.infrastructure.mapper.AppointmentMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class AppointmentRepositoryImpl implements AppointmentRepository {

    private final JpaAppointmentRepository jpaAppointmentRepository;
    private final AppointmentMapper appointmentMapper;

    public AppointmentRepositoryImpl(JpaAppointmentRepository jpaAppointmentRepository, AppointmentMapper appointmentMapper) {
        this.jpaAppointmentRepository = jpaAppointmentRepository;
        this.appointmentMapper = appointmentMapper;
    }

    @Override
    public Optional<Appointment> findById(Long id) {
        return jpaAppointmentRepository.findById(id).map(appointmentMapper::toDomain);
    }

    @Override
    public List<Appointment> findAll() {
        return jpaAppointmentRepository.findAll().stream()
                .map(appointmentMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Appointment save(Appointment appointment) {
        AppointmentEntity appointmentEntity = appointmentMapper.toEntity(appointment);
        return appointmentMapper.toDomain(jpaAppointmentRepository.save(appointmentEntity));
    }

    @Override
    public void deleteById(Long id) {
        jpaAppointmentRepository.deleteById(id);
    }
}
