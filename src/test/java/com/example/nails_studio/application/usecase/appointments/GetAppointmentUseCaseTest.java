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
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GetAppointmentUseCaseTest {

    private FakeAppointmentRepository appointmentRepository;
    private DomainFactory domainFactory;
    private GetAppointmentUseCase getAppointmentUseCase;

    @BeforeEach
    void setUp() {
        appointmentRepository = new FakeAppointmentRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        getAppointmentUseCase = new GetAppointmentUseCase(appointmentRepository);
    }

    @Test
    void getAppointmentById_appointmentExists_returnsAppointment() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        Appointment appointment = domainFactory.createAppointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);
        appointmentRepository.save(appointment);

        Optional<Appointment> foundAppointment = getAppointmentUseCase.getAppointmentById(appointment.getId());

        assertTrue(foundAppointment.isPresent());
        assertEquals(appointment.getId(), foundAppointment.get().getId());
    }

    @Test
    void getAppointmentById_appointmentDoesNotExist_returnsEmptyOptional() {
        Optional<Appointment> foundAppointment = getAppointmentUseCase.getAppointmentById(99L);
        assertFalse(foundAppointment.isPresent());
    }

    @Test
    void getAllAppointments_appointmentsExist_returnsAllAppointments() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime1 = LocalDateTime.now().plusDays(1);
        LocalDateTime dateTime2 = LocalDateTime.now().plusDays(2);

        appointmentRepository.save(domainFactory.createAppointment(null, client, service, dateTime1, "Confirmation1", AppointmentStatus.PLANNED));
        appointmentRepository.save(domainFactory.createAppointment(null, client, service, dateTime2, "Confirmation2", AppointmentStatus.PLANNED));

        List<Appointment> appointments = getAppointmentUseCase.getAllAppointments();

        assertEquals(2, appointments.size());
    }

    @Test
    void getAllAppointments_noAppointments_returnsEmptyList() {
        List<Appointment> appointments = getAppointmentUseCase.getAllAppointments();
        assertTrue(appointments.isEmpty());
    }
}
