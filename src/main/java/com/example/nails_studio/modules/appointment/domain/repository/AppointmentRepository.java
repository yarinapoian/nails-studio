package com.example.nails_studio.modules.appointment.domain.repository;

import com.example.nails_studio.modules.appointment.domain.model.Appointment;
import java.util.Optional;
import java.util.List;

public interface AppointmentRepository {
    Appointment save(Appointment appointment);
    Optional<Appointment> findById(Long id);
    List<Appointment> findAll();
    void deleteById(Long id);
}

