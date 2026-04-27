package com.example.nails_studio.application.command.appointments.handler;

import com.example.nails_studio.application.command.appointments.DeleteAppointmentCommand;
import com.example.nails_studio.domain.repository.AppointmentRepository;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
public class DeleteAppointmentCommandHandler {

    private final AppointmentRepository appointmentRepository;

    public DeleteAppointmentCommandHandler(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public void handle(DeleteAppointmentCommand command) {
        if (appointmentRepository.findById(command.getId()).isEmpty()) {
            throw new NoSuchElementException("Appointment not found with ID: " + command.getId());
        }
        appointmentRepository.deleteById(command.getId());
    }
}
