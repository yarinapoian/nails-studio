package com.example.nails_studio.domain.model;

import com.example.nails_studio.domain.enums.AppointmentStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {

    @Test
    void testAppointmentCreation() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);

        Appointment appointment = new Appointment(1L, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);

        assertNotNull(appointment);
        assertEquals(1L, appointment.getId());
        assertEquals(client, appointment.getClient());
        assertEquals(service, appointment.getService());
        assertEquals(dateTime, appointment.getDateTime());
        assertEquals("Confirmation", appointment.getResponse());
        assertEquals(AppointmentStatus.PLANNED, appointment.getStatus());
    }

    @Test
    void testAppointmentSetters() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);

        Appointment appointment = new Appointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);

        Client newClient = new Client(2L, "Jane Doe", "456", "jane@example.com", "Note2");
        Service newService = new Service(2L, "Pedicure", 30.0, 7.0, 90);
        LocalDateTime newDateTime = LocalDateTime.now().plusDays(2);

        appointment.setId(2L);
        appointment.setClient(newClient);
        appointment.setService(newService);
        appointment.setDateTime(newDateTime);
        appointment.setResponse("Updated Confirmation");
        appointment.setStatus(AppointmentStatus.COMPLETED);

        assertEquals(2L, appointment.getId());
        assertEquals(newClient, appointment.getClient());
        assertEquals(newService, appointment.getService());
        assertEquals(newDateTime, appointment.getDateTime());
        assertEquals("Updated Confirmation", appointment.getResponse());
        assertEquals(AppointmentStatus.COMPLETED, appointment.getStatus());
    }
}
