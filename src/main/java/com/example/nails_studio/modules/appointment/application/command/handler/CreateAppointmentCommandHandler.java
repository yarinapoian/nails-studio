package com.example.nails_studio.modules.appointment.application.command.handler;

import com.example.nails_studio.modules.appointment.application.command.CreateAppointmentCommand;
import com.example.nails_studio.modules.appointment.contracts.AppointmentCreatedEvent;
import com.example.nails_studio.modules.appointment.domain.model.Appointment;
import com.example.nails_studio.modules.appointment.domain.enums.AppointmentStatus;
import com.example.nails_studio.modules.appointment.domain.repository.AppointmentRepository;
import com.example.nails_studio.modules.appointment.domain.repository.ServiceRepository;
import com.example.nails_studio.modules.appointment.infrastructure.acl.ClientAcl;
import com.example.nails_studio.modules.shared.infrastructure.event.EventPublisher;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@Component
public class CreateAppointmentCommandHandler {
    private final AppointmentRepository appointmentRepository;
    private final ServiceRepository serviceRepository;
    private final ClientAcl clientAcl;
    private final EventPublisher eventPublisher;

    public CreateAppointmentCommandHandler(AppointmentRepository appointmentRepository,
                                          ServiceRepository serviceRepository,
                                          ClientAcl clientAcl,
                                          EventPublisher eventPublisher) {
        this.appointmentRepository = appointmentRepository;
        this.serviceRepository = serviceRepository;
        this.clientAcl = clientAcl;
        this.eventPublisher = eventPublisher;
    }

    public Appointment handle(CreateAppointmentCommand command) {
        if (!clientAcl.clientExists(command.getClientId())) {
            throw new NoSuchElementException("Client not found with ID: " + command.getClientId());
        }

        if (serviceRepository.findById(command.getServiceId()).isEmpty()) {
            throw new NoSuchElementException("Service not found with ID: " + command.getServiceId());
        }

        if (command.getAppointmentTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment time cannot be in the past.");
        }

        var clientReference = clientAcl.createClientReference(command.getClientId());
        var service = serviceRepository.findById(command.getServiceId()).get();

        Appointment appointment = new Appointment(
            null,
            clientReference,
            service,
            command.getAppointmentTime(),
            null,
            AppointmentStatus.PLANNED
        );

        Appointment savedAppointment = appointmentRepository.save(appointment);

        eventPublisher.publish(new AppointmentCreatedEvent(
            String.valueOf(savedAppointment.getId()),
            savedAppointment.getId(),
            savedAppointment.getClientReference().getClientId(),
            savedAppointment.getService().getName(),
            savedAppointment.getDateTime().toString()
        ));

        return savedAppointment;
    }
}

