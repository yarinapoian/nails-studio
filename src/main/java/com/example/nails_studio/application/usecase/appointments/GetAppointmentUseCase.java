package com.example.nails_studio.application.usecase.appointments;

import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.repository.AppointmentRepository;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@org.springframework.stereotype.Service
public class GetAppointmentUseCase {

    private final AppointmentRepository appointmentRepository;

    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}
