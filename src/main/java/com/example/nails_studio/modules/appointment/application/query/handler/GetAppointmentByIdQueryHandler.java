package com.example.nails_studio.modules.appointment.application.query.handler;

import com.example.nails_studio.modules.appointment.application.query.GetAppointmentByIdQuery;
import com.example.nails_studio.modules.appointment.domain.model.Appointment;
import com.example.nails_studio.modules.appointment.domain.repository.AppointmentRepository;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class GetAppointmentByIdQueryHandler {
    private final AppointmentRepository appointmentRepository;

    public GetAppointmentByIdQueryHandler(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public Optional<Appointment> handle(GetAppointmentByIdQuery query) {
        return appointmentRepository.findById(query.getId());
    }
}

