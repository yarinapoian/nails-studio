package com.example.nails_studio.application.query.appointments.handler;

import com.example.nails_studio.application.query.appointments.GetAllAppointmentsQuery;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.repository.AppointmentRepository;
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
