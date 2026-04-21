package com.example.nails_studio.application.usecase.appointments;

import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.repository.AppointmentRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@org.springframework.stereotype.Service
public class UpdateAppointmentUseCase {

    private final AppointmentRepository appointmentRepository;

    public Appointment updateAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }
}
