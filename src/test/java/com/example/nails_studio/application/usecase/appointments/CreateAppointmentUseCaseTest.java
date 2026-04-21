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

class CreateAppointmentUseCaseTest {

    private FakeAppointmentRepository appointmentRepository;
    private DomainFactory domainFactory;
    private CreateAppointmentUseCase createAppointmentUseCase;

    @BeforeEach
    void setUp() {
        appointmentRepository = new FakeAppointmentRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        createAppointmentUseCase = new CreateAppointmentUseCase(appointmentRepository, domainFactory);
    }

    @Test
    void createAppointment_validData_returnsSavedAppointment() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        String response = "Confirmation";
        AppointmentStatus status = AppointmentStatus.PLANNED;

        Appointment createdAppointment = createAppointmentUseCase.createAppointment(client, service, dateTime, response, status);

        assertNotNull(createdAppointment);
        assertNotNull(createdAppointment.getId());
        assertEquals(client, createdAppointment.getClient());
        assertEquals(service, createdAppointment.getService());
        assertEquals(dateTime, createdAppointment.getDateTime());
        assertEquals(response, createdAppointment.getResponse());
        assertEquals(status, createdAppointment.getStatus());

        Appointment foundAppointment = appointmentRepository.findById(createdAppointment.getId()).orElse(null);
        assertNotNull(foundAppointment);
        assertEquals(createdAppointment.getId(), foundAppointment.getId());
    }

    @Test
    void createAppointment_pastDateTime_throwsDomainException() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime pastDateTime = LocalDateTime.now().minusDays(1);
        String response = "Confirmation";
        AppointmentStatus status = AppointmentStatus.PLANNED;

        assertThrows(com.example.nails_studio.domain.exception.DomainException.class, () -> {
            createAppointmentUseCase.createAppointment(client, service, pastDateTime, response, status);
        });
    }
}
