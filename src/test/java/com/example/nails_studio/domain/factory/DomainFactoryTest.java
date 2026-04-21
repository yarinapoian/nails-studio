package com.example.nails_studio.domain.factory;

import com.example.nails_studio.domain.enums.AppointmentStatus;
import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.domain.repository.FakeClientRepository;
import com.example.nails_studio.domain.repository.FakeUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class DomainFactoryTest {

    private FakeClientRepository clientRepository;
    private FakeUserRepository userRepository;
    private DomainFactory domainFactory;

    @BeforeEach
    void setUp() {
        clientRepository = new FakeClientRepository();
        userRepository = new FakeUserRepository();
        domainFactory = new DomainFactory(clientRepository, userRepository);
    }

    @Test
    void createClient_validData_returnsClient() {
        Client client = domainFactory.createClient(null, "John Doe", "123-456-7890", "john.doe@example.com", "Note");
        assertNotNull(client);
        assertEquals("John Doe", client.getFullName());
        assertEquals("john.doe@example.com", client.getEmail());
    }

    @Test
    void createClient_invalidEmail_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createClient(null, "John Doe", "123-456-7890", "invalid-email", "Note");
        });
        assertEquals("Invalid email address", exception.getMessage());
    }

    @Test
    void createService_validData_returnsService() {
        Service service = domainFactory.createService(null, "Manicure", 25.0, 5.0, 60);
        assertNotNull(service);
        assertEquals("Manicure", service.getName());
        assertEquals(25.0, service.getCost());
    }

    @Test
    void createService_emptyName_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createService(null, "", 25.0, 5.0, 60);
        });
        assertEquals("Service name cannot be empty", exception.getMessage());
    }

    @Test
    void createService_nullName_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createService(null, null, 25.0, 5.0, 60);
        });
        assertEquals("Service name cannot be empty", exception.getMessage());
    }

    @Test
    void createService_negativeCost_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createService(null, "Manicure", -25.0, 5.0, 60);
        });
        assertEquals("Invalid service parameters", exception.getMessage());
    }

    @Test
    void createService_negativeCostOfMaterials_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createService(null, "Manicure", 25.0, -5.0, 60);
        });
        assertEquals("Invalid service parameters", exception.getMessage());
    }

    @Test
    void createService_zeroWorkTime_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createService(null, "Manicure", 25.0, 5.0, 0);
        });
        assertEquals("Invalid service parameters", exception.getMessage());
    }

    @Test
    void createStudio_validData_returnsStudio() {
        Studio studio = domainFactory.createStudio(null, "123 Main St", "9 AM - 6 PM", "555-123-4567");
        assertNotNull(studio);
        assertEquals("123 Main St", studio.getAddress());
    }

    @Test
    void createStudio_emptyAddress_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createStudio(null, "", "9 AM - 6 PM", "555-123-4567");
        });
        assertEquals("Studio address cannot be empty", exception.getMessage());
    }

    @Test
    void createStudio_nullAddress_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createStudio(null, null, "9 AM - 6 PM", "555-123-4567");
        });
        assertEquals("Studio address cannot be empty", exception.getMessage());
    }

    @Test
    void createUser_validData_returnsUser() {
        User user = domainFactory.createUser(null, "testuser", "password123");
        assertNotNull(user);
        assertEquals("testuser", user.getUsername());
    }

    @Test
    void createUser_emptyUsername_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createUser(null, "", "password123");
        });
        assertEquals("Username cannot be empty", exception.getMessage());
    }

    @Test
    void createUser_nullUsername_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createUser(null, null, "password123");
        });
        assertEquals("Username cannot be empty", exception.getMessage());
    }

    @Test
    void createUser_shortPassword_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createUser(null, "testuser2", "short");
        });
        assertEquals("Password must be at least 6 characters long", exception.getMessage());
    }

    @Test
    void createUser_nullPassword_throwsDomainException() {
        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createUser(null, "testuser2", null);
        });
        assertEquals("Password must be at least 6 characters long", exception.getMessage());
    }

    @Test
    void createAppointment_validData_returnsAppointment() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);

        Appointment appointment = domainFactory.createAppointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);
        assertNotNull(appointment);
        assertEquals(client, appointment.getClient());
        assertEquals(service, appointment.getService());
        assertEquals(dateTime, appointment.getDateTime());
    }

    @Test
    void createAppointment_pastDateTime_throwsDomainException() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime pastDateTime = LocalDateTime.now().minusDays(1);

        DomainException exception = assertThrows(DomainException.class, () -> {
            domainFactory.createAppointment(null, client, service, pastDateTime, "Confirmation", AppointmentStatus.PLANNED);
        });
        assertEquals("Cannot create an appointment in the past", exception.getMessage());
    }
}
