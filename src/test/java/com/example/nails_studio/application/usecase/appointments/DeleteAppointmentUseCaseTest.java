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

class DeleteAppointmentUseCaseTest {

    private FakeAppointmentRepository appointmentRepository;
    private DomainFactory domainFactory;
    private DeleteAppointmentUseCase deleteAppointmentUseCase;

    @BeforeEach
    void setUp() {
        appointmentRepository = new FakeAppointmentRepository();
        domainFactory = new DomainFactory(new FakeClientRepository(), new FakeUserRepository());
        deleteAppointmentUseCase = new DeleteAppointmentUseCase(appointmentRepository);
    }

    @Test
    void deleteAppointmentById_appointmentExists_appointmentIsDeleted() {
        Client client = new Client(1L, "John Doe", "123", "john@example.com", "Note");
        Service service = new Service(1L, "Manicure", 25.0, 5.0, 60);
        LocalDateTime dateTime = LocalDateTime.now().plusDays(1);
        Appointment appointment = domainFactory.createAppointment(null, client, service, dateTime, "Confirmation", AppointmentStatus.PLANNED);
        appointmentRepository.save(appointment);

        assertTrue(appointmentRepository.findById(appointment.getId()).isPresent());

        deleteAppointmentUseCase.deleteAppointmentById(appointment.getId());

        assertFalse(appointmentRepository.findById(appointment.getId()).isPresent());
    }

    @Test
    void deleteAppointmentById_appointmentDoesNotExist_noError() {
        assertDoesNotThrow(() -> deleteAppointmentUseCase.deleteAppointmentById(99L));
    }
}
