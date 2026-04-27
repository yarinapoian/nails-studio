package com.example.nails_studio.application.command.appointments.handler;

import com.example.nails_studio.application.command.appointments.UpdateAppointmentCommand;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.AppointmentRepository;
import com.example.nails_studio.domain.repository.ClientRepository;
import com.example.nails_studio.domain.repository.ServiceRepository;
import com.example.nails_studio.event.AppointmentUpdatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@Component
public class UpdateAppointmentCommandHandler {

    private final AppointmentRepository appointmentRepository;
    private final ClientRepository clientRepository;
    private final ServiceRepository serviceRepository;
    private final ApplicationEventPublisher eventPublisher;

    public UpdateAppointmentCommandHandler(AppointmentRepository appointmentRepository,
                                           ClientRepository clientRepository,
                                           ServiceRepository serviceRepository,
                                           ApplicationEventPublisher eventPublisher) {
        this.appointmentRepository = appointmentRepository;
        this.clientRepository = clientRepository;
        this.serviceRepository = serviceRepository;
        this.eventPublisher = eventPublisher;
    }

    public Appointment handle(UpdateAppointmentCommand command) {
        Appointment existingAppointment = appointmentRepository.findById(command.getId())
                .orElseThrow(() -> new NoSuchElementException("Appointment not found with ID: " + command.getId()));

        Client client = clientRepository.findById(command.getClientId())
                .orElseThrow(() -> new NoSuchElementException("Client not found with ID: " + command.getClientId()));

        Service service = serviceRepository.findById(command.getServiceId())
                .orElseThrow(() -> new NoSuchElementException("Service not found with ID: " + command.getServiceId()));

        if (command.getAppointmentTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment time cannot be in the past.");
        }

        existingAppointment.setClient(client);
        existingAppointment.setService(service);
        existingAppointment.setDateTime(command.getAppointmentTime());
        existingAppointment.setResponse(command.getResponse());
        existingAppointment.setStatus(command.getStatus());

        Appointment updatedAppointment = appointmentRepository.save(existingAppointment);

        eventPublisher.publishEvent(new AppointmentUpdatedEvent(this, updatedAppointment));

        return updatedAppointment;
    }
}
