package com.example.nails_studio.application.usecase.appointments.command;

import com.example.nails_studio.application.command.appointments.CreateAppointmentCommand;
import com.example.nails_studio.application.command.appointments.handler.CreateAppointmentCommandHandler;
import com.example.nails_studio.domain.enums.AppointmentStatus;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeAppointmentRepository;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import com.example.nails_studio.notification.TestEmailSender;
import com.example.nails_studio.notification.TestNotificationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class CreateAppointmentCommandHandlerTest {

    private FakeAppointmentRepository appointmentRepository;
    private FakeClientRepository clientRepository;
    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private TestNotificationService notificationService;
    private TestEmailSender emailSender;
    private CreateAppointmentCommandHandler createAppointmentCommandHandler;

    @BeforeEach
    void setUp() {
        appointmentRepository = new FakeAppointmentRepository();
        clientRepository = new FakeClientRepository();
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        emailSender = new TestEmailSender();
        notificationService = new TestNotificationService(emailSender);
        createAppointmentCommandHandler = new CreateAppointmentCommandHandler(
                appointmentRepository,
                clientRepository,
                serviceRepository,
                domainFactory,
                notificationService
        );
    }

    @Test
    void handle_validData_returnsSavedAppointment() {
        Client client = domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note");
        clientRepository.save(client);
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);

        CreateAppointmentCommand command = new CreateAppointmentCommand(client.getId(), service.getId(), dateTime);

        Appointment createdAppointment = createAppointmentCommandHandler.handle(command);

        assertNotNull(createdAppointment);
        assertNotNull(createdAppointment.getId());
        assertEquals(client.getId(), createdAppointment.getClient().getId());
        assertEquals(service.getId(), createdAppointment.getService().getId());
        assertEquals(dateTime, createdAppointment.getDateTime());
        assertEquals(AppointmentStatus.PLANNED, createdAppointment.getStatus());

        Appointment foundAppointment = appointmentRepository.findById(createdAppointment.getId()).orElse(null);
        assertNotNull(foundAppointment);
        assertEquals(createdAppointment.getId(), foundAppointment.getId());

        assertTrue(notificationService.sendAppointmentConfirmationCalled);
        assertEquals(createdAppointment.getId(), notificationService.confirmedAppointment.getId());
        assertTrue(emailSender.sendEmailCalled);
    }

    @Test
    void handle_pastDateTime_throwsIllegalArgumentException() {
        Client client = domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note");
        clientRepository.save(client);
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);
        LocalDateTime pastDateTime = LocalDateTime.now().minusDays(1);

        CreateAppointmentCommand command = new CreateAppointmentCommand(client.getId(), service.getId(), pastDateTime);

        assertThrows(IllegalArgumentException.class, () -> {
            createAppointmentCommandHandler.handle(command);
        });
        assertFalse(notificationService.sendAppointmentConfirmationCalled);
        assertFalse(emailSender.sendEmailCalled);
    }

    @Test
    void handle_clientNotFound_throwsNoSuchElementException() {
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);

        CreateAppointmentCommand command = new CreateAppointmentCommand(99L, service.getId(), dateTime);

        assertThrows(NoSuchElementException.class, () -> {
            createAppointmentCommandHandler.handle(command);
        });
        assertFalse(notificationService.sendAppointmentConfirmationCalled);
        assertFalse(emailSender.sendEmailCalled);
    }

    @Test
    void handle_serviceNotFound_throwsNoSuchElementException() {
        Client client = domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note");
        clientRepository.save(client);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);

        CreateAppointmentCommand command = new CreateAppointmentCommand(client.getId(), 99L, dateTime);

        assertThrows(NoSuchElementException.class, () -> {
            createAppointmentCommandHandler.handle(command);
        });
        assertFalse(notificationService.sendAppointmentConfirmationCalled);
        assertFalse(emailSender.sendEmailCalled);
    }
}
