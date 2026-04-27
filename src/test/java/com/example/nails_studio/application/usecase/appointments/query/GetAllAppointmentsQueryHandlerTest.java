package com.example.nails_studio.application.usecase.appointments.query;

import com.example.nails_studio.application.query.appointments.GetAllAppointmentsQuery;
import com.example.nails_studio.application.query.appointments.handler.GetAllAppointmentsQueryHandler;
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

import static org.junit.jupiter.api.Assertions.*;

class GetAllAppointmentsQueryHandlerTest {

    private FakeAppointmentRepository appointmentRepository;
    private DomainFactory domainFactory;
    private GetAllAppointmentsQueryHandler getAllAppointmentsQueryHandler;

    @BeforeEach
    void setUp() {
        appointmentRepository = new FakeAppointmentRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        getAllAppointmentsQueryHandler = new GetAllAppointmentsQueryHandler(appointmentRepository);
    }

    @Test
    void handle_appointmentsExist_returnsAllAppointments() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime1 = LocalDateTime.now().plusDays(1);
        LocalDateTime dateTime2 = LocalDateTime.now().plusDays(2);

        appointmentRepository.save(domainFactory.createAppointment(null, client, service, dateTime1, "Confirmation1", AppointmentStatus.PLANNED));
        appointmentRepository.save(domainFactory.createAppointment(null, client, service, dateTime2, "Confirmation2", AppointmentStatus.PLANNED));

        GetAllAppointmentsQuery query = new GetAllAppointmentsQuery();
        List<Appointment> appointments = getAllAppointmentsQueryHandler.handle(query);

        assertEquals(2, appointments.size());
    }

    @Test
    void handle_noAppointments_returnsEmptyList() {
        GetAllAppointmentsQuery query = new GetAllAppointmentsQuery();
        List<Appointment> appointments = getAllAppointmentsQueryHandler.handle(query);
        assertTrue(appointments.isEmpty());
    }
}
