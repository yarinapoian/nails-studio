package com.example.nails_studio.application.usecase.appointments;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.AppointmentRepository;
import com.example.nails_studio.domain.enums.AppointmentStatus;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@org.springframework.stereotype.Service
public class CreateAppointmentUseCase {

    private final AppointmentRepository appointmentRepository;
    private final DomainFactory domainFactory;

    public Appointment createAppointment(Client client, Service service, LocalDateTime dateTime, String response, AppointmentStatus status) {
        Appointment appointment = domainFactory.createAppointment(null, client, service, dateTime, response, status);
        return appointmentRepository.save(appointment);
    }
}
