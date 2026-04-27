package com.example.nails_studio.application.command.appointments.handler;

import com.example.nails_studio.application.command.appointments.CreateAppointmentCommand;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.AppointmentRepository;
import com.example.nails_studio.domain.repository.ClientRepository;
import com.example.nails_studio.domain.repository.ServiceRepository;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.enums.AppointmentStatus;
import com.example.nails_studio.notification.NotificationService;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@Component
public class CreateAppointmentCommandHandler {

    private final AppointmentRepository appointmentRepository;
    private final ClientRepository clientRepository;
    private final ServiceRepository serviceRepository;
    private final DomainFactory domainFactory;
    private final NotificationService notificationService;

    public CreateAppointmentCommandHandler(AppointmentRepository appointmentRepository,
                                           ClientRepository clientRepository,
                                           ServiceRepository serviceRepository,
                                           DomainFactory domainFactory,
                                           NotificationService notificationService) {
        this.appointmentRepository = appointmentRepository;
        this.clientRepository = clientRepository;
        this.serviceRepository = serviceRepository;
        this.domainFactory = domainFactory;
        this.notificationService = notificationService;
    }

    public Appointment handle(CreateAppointmentCommand command) {
        Client client = clientRepository.findById(command.getClientId())
                .orElseThrow(() -> new NoSuchElementException("Client not found with ID: " + command.getClientId()));

        Service service = serviceRepository.findById(command.getServiceId())
                .orElseThrow(() -> new NoSuchElementException("Service not found with ID: " + command.getServiceId()));

        if (command.getAppointmentTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment time cannot be in the past.");
        }

        Appointment appointment = domainFactory.createAppointment(
                null,
                client,
                service,
                command.getAppointmentTime(),
                null,
                AppointmentStatus.PLANNED
        );

        Appointment savedAppointment = appointmentRepository.save(appointment);
        notificationService.sendAppointmentConfirmation(savedAppointment);

        return savedAppointment;
    }
}
