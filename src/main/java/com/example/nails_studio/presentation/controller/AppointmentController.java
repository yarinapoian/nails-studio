package com.example.nails_studio.presentation.controller;

import com.example.nails_studio.application.usecase.appointments.CreateAppointmentUseCase;
import com.example.nails_studio.application.usecase.appointments.DeleteAppointmentUseCase;
import com.example.nails_studio.application.usecase.appointments.GetAppointmentUseCase;
import com.example.nails_studio.application.usecase.appointments.UpdateAppointmentUseCase;
import com.example.nails_studio.application.usecase.clients.GetClientUseCase;
import com.example.nails_studio.application.usecase.services.GetServiceUseCase;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.presentation.dto.AppointmentDto;
import com.example.nails_studio.presentation.mapper.AppointmentDtoMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
public class AppointmentController {

    private final CreateAppointmentUseCase createAppointmentUseCase;
    private final GetAppointmentUseCase getAppointmentUseCase;
    private final UpdateAppointmentUseCase updateAppointmentUseCase;
    private final DeleteAppointmentUseCase deleteAppointmentUseCase;
    private final GetClientUseCase getClientUseCase;
    private final GetServiceUseCase getServiceUseCase;
    private final AppointmentDtoMapper appointmentDtoMapper;

    @PostMapping("/appointments")
    public ResponseEntity<AppointmentDto> createAppointment(@RequestBody AppointmentDto appointmentDto) {
        Optional<Client> clientOptional = getClientUseCase.getClientById(appointmentDto.getClientId());
        Optional<Service> serviceOptional = getServiceUseCase.getServiceById(appointmentDto.getServiceId());

        if (clientOptional.isEmpty() || serviceOptional.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Appointment appointment = createAppointmentUseCase.createAppointment(
                clientOptional.get(),
                serviceOptional.get(),
                appointmentDto.getDateTime(),
                appointmentDto.getResponse(),
                appointmentDto.getStatus()
        );
        return new ResponseEntity<>(appointmentDtoMapper.toDto(appointment), HttpStatus.CREATED);
    }

    @GetMapping("/appointments/{id}")
    public ResponseEntity<AppointmentDto> getAppointmentById(@PathVariable Long id) {
        return getAppointmentUseCase.getAppointmentById(id)
                .map(appointmentDtoMapper::toDto)
                .map(appointmentDto -> new ResponseEntity<>(appointmentDto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentDto>> getAllAppointments() {
        List<AppointmentDto> appointments = getAppointmentUseCase.getAllAppointments().stream()
                .map(appointmentDtoMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @PutMapping("/appointments/{id}")
    public ResponseEntity<AppointmentDto> updateAppointment(@PathVariable Long id, @RequestBody AppointmentDto appointmentDto) {
        return getAppointmentUseCase.getAppointmentById(id)
                .map(existingAppointment -> {
                    Optional<Client> clientOptional = getClientUseCase.getClientById(appointmentDto.getClientId());
                    Optional<Service> serviceOptional = getServiceUseCase.getServiceById(appointmentDto.getServiceId());

                    if (clientOptional.isEmpty() || serviceOptional.isEmpty()) {
                        return new ResponseEntity<AppointmentDto>(HttpStatus.BAD_REQUEST);
                    }

                    existingAppointment.setClient(clientOptional.get());
                    existingAppointment.setService(serviceOptional.get());
                    existingAppointment.setDateTime(appointmentDto.getDateTime());
                    existingAppointment.setResponse(appointmentDto.getResponse());
                    existingAppointment.setStatus(appointmentDto.getStatus());
                    Appointment updatedAppointment = updateAppointmentUseCase.updateAppointment(existingAppointment);
                    return new ResponseEntity<>(appointmentDtoMapper.toDto(updatedAppointment), HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/appointments/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        deleteAppointmentUseCase.deleteAppointmentById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
