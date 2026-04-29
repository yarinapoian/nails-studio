package com.example.nails_studio.modules.appointment.application.command.handler;

import com.example.nails_studio.modules.appointment.application.command.UpdateAppointmentCommand;
import com.example.nails_studio.modules.appointment.contracts.AppointmentUpdatedEvent;
import com.example.nails_studio.modules.appointment.domain.model.Appointment;
import com.example.nails_studio.modules.appointment.domain.repository.AppointmentRepository;
import com.example.nails_studio.modules.appointment.domain.repository.ServiceRepository;
import com.example.nails_studio.modules.appointment.infrastructure.acl.ClientAcl;
import com.example.nails_studio.modules.shared.infrastructure.event.EventPublisher;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@Component
public class UpdateAppointmentCommandHandler {
    private final AppointmentRepository appointmentRepository;
    private final ServiceRepository serviceRepository;
    private final ClientAcl clientAcl;
    private final EventPublisher eventPublisher;

    public UpdateAppointmentCommandHandler(AppointmentRepository appointmentRepository,
                                         ServiceRepository serviceRepository,
                                         ClientAcl clientAcl,
                                         EventPublisher eventPublisher) {
        this.appointmentRepository = appointmentRepository;
        this.serviceRepository = serviceRepository;
        this.clientAcl = clientAcl;
        this.eventPublisher = eventPublisher;
    }

    public Appointment handle(UpdateAppointmentCommand command) {
        Appointment existingAppointment = appointmentRepository.findById(command.getId())
            .orElseThrow(() -> new NoSuchElementException("Appointment not found with ID: " + command.getId()));

        if (!clientAcl.clientExists(command.getClientId())) {
            throw new NoSuchElementException("Client not found with ID: " + command.getClientId());
        }

        if (serviceRepository.findById(command.getServiceId()).isEmpty()) {
            throw new NoSuchElementException("Service not found with ID: " + command.getServiceId());
        }

        if (command.getAppointmentTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment time cannot be in the past.");
        }

        existingAppointment.setClientReference(clientAcl.createClientReference(command.getClientId()));
        existingAppointment.setService(serviceRepository.findById(command.getServiceId()).get());
        existingAppointment.setDateTime(command.getAppointmentTime());
        existingAppointment.setResponse(command.getResponse());
        existingAppointment.setStatus(command.getStatus());

        Appointment updatedAppointment = appointmentRepository.save(existingAppointment);

        eventPublisher.publish(new AppointmentUpdatedEvent(
            String.valueOf(updatedAppointment.getId()),
            updatedAppointment.getId(),
            updatedAppointment.getClientReference().getClientId(),
            updatedAppointment.getService().getName(),
            updatedAppointment.getDateTime().toString(),
            updatedAppointment.getStatus().name()
        ));

        return updatedAppointment;
    }
}

