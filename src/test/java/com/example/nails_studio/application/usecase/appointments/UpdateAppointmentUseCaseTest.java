package com.example.nails_studio.application.usecase.appointments;

import com.example.nails_studio.domain.enums.AppointmentStatus;
import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.repository.FakeAppointmentRepository;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class UpdateAppointmentUseCaseTest {

    private FakeAppointmentRepository appointmentRepository;
    private DomainFactory domainFactory;
    private UpdateAppointmentUseCase updateAppointmentUseCase;

    @BeforeEach
    void setUp() {
        appointmentRepository = new FakeAppointmentRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        updateAppointmentUseCase = new UpdateAppointmentUseCase(appointmentRepository);
    }

    @Test
    void updateAppointment_existingAppointment_updatesAndReturnsAppointment() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        Appointment originalAppointment = domainFactory.createAppointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);
        appointmentRepository.save(originalAppointment);

        originalAppointment.setResponse("Updated Confirmation");
        originalAppointment.setStatus(AppointmentStatus.COMPLETED);

        Appointment updatedAppointment = updateAppointmentUseCase.updateAppointment(originalAppointment);

        assertNotNull(updatedAppointment);
        assertEquals(originalAppointment.getId(), updatedAppointment.getId());
        assertEquals("Updated Confirmation", updatedAppointment.getResponse());
        assertEquals(AppointmentStatus.COMPLETED, updatedAppointment.getStatus());

        Appointment foundAppointment = appointmentRepository.findById(originalAppointment.getId()).orElse(null);
        assertNotNull(foundAppointment);
        assertEquals("Updated Confirmation", foundAppointment.getResponse());
        assertEquals(AppointmentStatus.COMPLETED, foundAppointment.getStatus());
    }

    @Test
    void updateAppointment_nonExistingAppointment_createsNewAppointment() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        Appointment newAppointment = new Appointment(null, client, service, dateTime, "New Confirmation", AppointmentStatus.PLANNED);

        Appointment savedAppointment = updateAppointmentUseCase.updateAppointment(newAppointment);

        assertNotNull(savedAppointment);
        assertNotNull(savedAppointment.getId());
        assertEquals("New Confirmation", savedAppointment.getResponse());

        Appointment foundAppointment = appointmentRepository.findById(savedAppointment.getId()).orElse(null);
        assertNotNull(foundAppointment);
        assertEquals("New Confirmation", foundAppointment.getResponse());
    }
}
