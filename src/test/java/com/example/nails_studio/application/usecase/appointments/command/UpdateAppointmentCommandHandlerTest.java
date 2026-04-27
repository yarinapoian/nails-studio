package com.example.nails_studio.application.usecase.appointments.command;

import com.example.nails_studio.application.command.appointments.UpdateAppointmentCommand;
import com.example.nails_studio.application.command.appointments.handler.UpdateAppointmentCommandHandler;
import com.example.nails_studio.domain.enums.AppointmentStatus;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeAppointmentRepository;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeServiceRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class UpdateAppointmentCommandHandlerTest {

    private FakeAppointmentRepository appointmentRepository;
    private FakeClientRepository clientRepository;
    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private UpdateAppointmentCommandHandler updateAppointmentCommandHandler;

    @BeforeEach
    void setUp() {
        appointmentRepository = new FakeAppointmentRepository();
        clientRepository = new FakeClientRepository();
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        updateAppointmentCommandHandler = new UpdateAppointmentCommandHandler(
                appointmentRepository,
                clientRepository,
                serviceRepository
        );
    }

    @Test
    void handle_existingAppointment_updatesAndReturnsAppointment() {
        Client client = domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note");
        clientRepository.save(client);
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        Appointment originalAppointment = domainFactory.createAppointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);
        appointmentRepository.save(originalAppointment);

        String updatedResponse = "Updated Confirmation";
        AppointmentStatus updatedStatus = AppointmentStatus.COMPLETED;
        UpdateAppointmentCommand command = new UpdateAppointmentCommand(
                originalAppointment.getId(),
                client.getId(),
                service.getId(),
                originalAppointment.getDateTime(),
                updatedResponse,
                updatedStatus
        );

        Appointment updatedAppointment = updateAppointmentCommandHandler.handle(command);

        assertNotNull(updatedAppointment);
        assertEquals(originalAppointment.getId(), updatedAppointment.getId());
        assertEquals(updatedResponse, updatedAppointment.getResponse());
        assertEquals(updatedStatus, updatedAppointment.getStatus());

        Appointment foundAppointment = appointmentRepository.findById(originalAppointment.getId()).orElse(null);
        assertNotNull(foundAppointment);
        assertEquals(updatedResponse, foundAppointment.getResponse());
        assertEquals(updatedStatus, foundAppointment.getStatus());
    }

    @Test
    void handle_nonExistingAppointment_throwsNoSuchElementException() {
        Client client = domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note");
        clientRepository.save(client);
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);

        UpdateAppointmentCommand command = new UpdateAppointmentCommand(
                99L,
                client.getId(),
                service.getId(),
                dateTime,
                "New Confirmation",
                AppointmentStatus.PLANNED
        );

        assertThrows(NoSuchElementException.class, () -> {
            updateAppointmentCommandHandler.handle(command);
        });
    }

    @Test
    void handle_clientNotFound_throwsNoSuchElementException() {
        Client client = domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note");
        clientRepository.save(client);
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        Appointment originalAppointment = domainFactory.createAppointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);
        appointmentRepository.save(originalAppointment);

        UpdateAppointmentCommand command = new UpdateAppointmentCommand(
                originalAppointment.getId(),
                99L,
                service.getId(),
                dateTime,
                "Updated Confirmation",
                AppointmentStatus.PLANNED
        );

        assertThrows(NoSuchElementException.class, () -> {
            updateAppointmentCommandHandler.handle(command);
        });
    }

    @Test
    void handle_serviceNotFound_throwsNoSuchElementException() {
        Client client = domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note");
        clientRepository.save(client);
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        Appointment originalAppointment = domainFactory.createAppointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);
        appointmentRepository.save(originalAppointment);

        UpdateAppointmentCommand command = new UpdateAppointmentCommand(
                originalAppointment.getId(),
                client.getId(),
                99L,
                dateTime,
                "Updated Confirmation",
                AppointmentStatus.PLANNED
        );

        assertThrows(NoSuchElementException.class, () -> {
            updateAppointmentCommandHandler.handle(command);
        });
    }

    @Test
    void handle_pastDateTime_throwsIllegalArgumentException() {
        Client client = domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note");
        clientRepository.save(client);
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        Appointment originalAppointment = domainFactory.createAppointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);
        appointmentRepository.save(originalAppointment);

        UpdateAppointmentCommand command = new UpdateAppointmentCommand(
                originalAppointment.getId(),
                client.getId(),
                service.getId(),
                LocalDateTime.now().minusDays(1),
                "Updated Confirmation",
                AppointmentStatus.PLANNED
        );

        assertThrows(IllegalArgumentException.class, () -> {
            updateAppointmentCommandHandler.handle(command);
        });
    }
}
