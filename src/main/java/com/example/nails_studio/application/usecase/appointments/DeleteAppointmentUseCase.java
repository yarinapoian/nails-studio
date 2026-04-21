package com.example.nails_studio.application.usecase.appointments;

import com.example.nails_studio.domain.repository.AppointmentRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@org.springframework.stereotype.Service
public class DeleteAppointmentUseCase {

    private final AppointmentRepository appointmentRepository;

    public void deleteAppointmentById(Long id) {
        appointmentRepository.deleteById(id);
    }
}
