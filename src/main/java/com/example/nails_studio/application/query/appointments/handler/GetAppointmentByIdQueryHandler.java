package com.example.nails_studio.application.query.appointments.handler;

import com.example.nails_studio.application.query.appointments.GetAppointmentByIdQuery;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.repository.AppointmentRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GetAppointmentByIdQueryHandler {

    private final AppointmentRepository appointmentRepository;

    public GetAppointmentByIdQueryHandler(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public Optional<Appointment> handle(GetAppointmentByIdQuery query) {
        return appointmentRepository.findById(query.getAppointmentId());
    }
}
