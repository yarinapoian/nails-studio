package com.example.nails_studio.application.usecase.appointments.command;

import com.example.nails_studio.application.command.appointments.DeleteAppointmentCommand;
import com.example.nails_studio.application.command.appointments.handler.DeleteAppointmentCommandHandler;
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

class DeleteAppointmentCommandHandlerTest {

    private FakeAppointmentRepository appointmentRepository;
    private FakeClientRepository clientRepository;
    private FakeServiceRepository serviceRepository;
    private DomainFactory domainFactory;
    private DeleteAppointmentCommandHandler deleteAppointmentCommandHandler;

    @BeforeEach
    void setUp() {
        appointmentRepository = new FakeAppointmentRepository();
        clientRepository = new FakeClientRepository();
        serviceRepository = new FakeServiceRepository();
        domainFactory = new DomainFactory(clientRepository, new FakeUserRepository());
        deleteAppointmentCommandHandler = new DeleteAppointmentCommandHandler(appointmentRepository);
    }

    @Test
    void handle_appointmentExists_appointmentIsDeleted() {
        Client client = domainFactory.createClient(null, "John Doe", "123", "john@example.com", "Note");
        clientRepository.save(client);
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        serviceRepository.save(service);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        Appointment appointment = domainFactory.createAppointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);
        appointmentRepository.save(appointment);

        assertTrue(appointmentRepository.findById(appointment.getId()).isPresent());

        DeleteAppointmentCommand command = new DeleteAppointmentCommand(appointment.getId());
        deleteAppointmentCommandHandler.handle(command);

        assertFalse(appointmentRepository.findById(appointment.getId()).isPresent());
    }

    @Test
    void handle_appointmentDoesNotExist_throwsNoSuchElementException() {
        DeleteAppointmentCommand command = new DeleteAppointmentCommand(99L);
        assertThrows(NoSuchElementException.class, () -> deleteAppointmentCommandHandler.handle(command));
    }
}
