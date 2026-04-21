package com.example.nails_studio.domain.repository;

import com.example.nails_studio.domain.model.Appointment;

import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {
    Optional<Appointment> findById(Long id);
    List<Appointment> findAll();
    Appointment save(Appointment appointment);
    void deleteById(Long id);
}
