package com.example.nails_studio.application.usecase.appointments.query;

import com.example.nails_studio.application.query.appointments.GetAppointmentByIdQuery;
import com.example.nails_studio.application.query.appointments.handler.GetAppointmentByIdQueryHandler;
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
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GetAppointmentByIdQueryHandlerTest {

    private FakeAppointmentRepository appointmentRepository;
    private DomainFactory domainFactory;
    private GetAppointmentByIdQueryHandler getAppointmentByIdQueryHandler;

    @BeforeEach
    void setUp() {
        appointmentRepository = new FakeAppointmentRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        getAppointmentByIdQueryHandler = new GetAppointmentByIdQueryHandler(appointmentRepository);
    }

    @Test
    void handle_appointmentExists_returnsAppointment() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        Appointment appointment = domainFactory.createAppointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);
        appointmentRepository.save(appointment);

        GetAppointmentByIdQuery query = new GetAppointmentByIdQuery(appointment.getId());
        Optional<Appointment> foundAppointment = getAppointmentByIdQueryHandler.handle(query);

        assertTrue(foundAppointment.isPresent());
        assertEquals(appointment.getId(), foundAppointment.get().getId());
    }

    @Test
    void handle_appointmentDoesNotExist_returnsEmptyOptional() {
        GetAppointmentByIdQuery query = new GetAppointmentByIdQuery(99L);
        Optional<Appointment> foundAppointment = getAppointmentByIdQueryHandler.handle(query);
        assertFalse(foundAppointment.isPresent());
    }
}
