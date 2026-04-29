package com.example.nails_studio.modules.appointment.application.query.handler;

import com.example.nails_studio.modules.appointment.application.query.GetAllAppointmentsQuery;
import com.example.nails_studio.modules.appointment.domain.model.Appointment;
import com.example.nails_studio.modules.appointment.domain.repository.AppointmentRepository;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class GetAllAppointmentsQueryHandler {
    private final AppointmentRepository appointmentRepository;

    public GetAllAppointmentsQueryHandler(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public List<Appointment> handle(GetAllAppointmentsQuery query) {
        return appointmentRepository.findAll();
    }
}

