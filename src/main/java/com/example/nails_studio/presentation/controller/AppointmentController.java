package com.example.nails_studio.presentation.controller;

import com.example.nails_studio.application.command.appointments.CreateAppointmentCommand;
import com.example.nails_studio.application.command.appointments.DeleteAppointmentCommand;
import com.example.nails_studio.application.command.appointments.UpdateAppointmentCommand;
import com.example.nails_studio.application.command.appointments.handler.CreateAppointmentCommandHandler;
import com.example.nails_studio.application.command.appointments.handler.DeleteAppointmentCommandHandler;
import com.example.nails_studio.application.command.appointments.handler.UpdateAppointmentCommandHandler;
import com.example.nails_studio.application.query.appointments.GetAllAppointmentsQuery;
import com.example.nails_studio.application.query.appointments.GetAppointmentByIdQuery;
import com.example.nails_studio.application.query.appointments.handler.GetAllAppointmentsQueryHandler;
import com.example.nails_studio.application.query.appointments.handler.GetAppointmentByIdQueryHandler;
import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.presentation.dto.AppointmentDto;
import com.example.nails_studio.presentation.mapper.AppointmentDtoMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
public class AppointmentController {

    private final CreateAppointmentCommandHandler createAppointmentCommandHandler;
    private final UpdateAppointmentCommandHandler updateAppointmentCommandHandler;
    private final DeleteAppointmentCommandHandler deleteAppointmentCommandHandler;
    private final GetAppointmentByIdQueryHandler getAppointmentByIdQueryHandler;
    private final GetAllAppointmentsQueryHandler getAllAppointmentsQueryHandler;
    private final AppointmentDtoMapper appointmentDtoMapper;

    @PostMapping("/appointments")
    public ResponseEntity<AppointmentDto> createAppointment(@RequestBody AppointmentDto appointmentDto) {
        try {
            CreateAppointmentCommand command = new CreateAppointmentCommand(
                    appointmentDto.getClientId(),
                    appointmentDto.getServiceId(),
                    appointmentDto.getDateTime()
            );
            Appointment appointment = createAppointmentCommandHandler.handle(command);
            return new ResponseEntity<>(appointmentDtoMapper.toDto(appointment), HttpStatus.CREATED);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/appointments/{id}")
    public ResponseEntity<AppointmentDto> getAppointmentById(@PathVariable Long id) {
        GetAppointmentByIdQuery query = new GetAppointmentByIdQuery(id);
        return getAppointmentByIdQueryHandler.handle(query)
                .map(appointmentDtoMapper::toDto)
                .map(appointmentDto -> new ResponseEntity<>(appointmentDto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentDto>> getAllAppointments() {
        GetAllAppointmentsQuery query = new GetAllAppointmentsQuery();
        List<AppointmentDto> appointments = getAllAppointmentsQueryHandler.handle(query).stream()
                .map(appointmentDtoMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @PutMapping("/appointments/{id}")
    public ResponseEntity<AppointmentDto> updateAppointment(@PathVariable Long id, @RequestBody AppointmentDto appointmentDto) {
        try {
            UpdateAppointmentCommand command = new UpdateAppointmentCommand(
                    id,
                    appointmentDto.getClientId(),
                    appointmentDto.getServiceId(),
                    appointmentDto.getDateTime(),
                    appointmentDto.getResponse(),
                    appointmentDto.getStatus()
            );
            Appointment updatedAppointment = updateAppointmentCommandHandler.handle(command);
            return new ResponseEntity<>(appointmentDtoMapper.toDto(updatedAppointment), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/appointments/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        try {
            DeleteAppointmentCommand command = new DeleteAppointmentCommand(id);
            deleteAppointmentCommandHandler.handle(command);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
