package com.example.nails_studio.modules.appointment.presentation.controller;

import com.example.nails_studio.modules.appointment.application.command.CreateAppointmentCommand;
import com.example.nails_studio.modules.appointment.application.command.UpdateAppointmentCommand;
import com.example.nails_studio.modules.appointment.application.command.DeleteAppointmentCommand;
import com.example.nails_studio.modules.appointment.application.command.handler.CreateAppointmentCommandHandler;
import com.example.nails_studio.modules.appointment.application.command.handler.UpdateAppointmentCommandHandler;
import com.example.nails_studio.modules.appointment.application.command.handler.DeleteAppointmentCommandHandler;
import com.example.nails_studio.modules.appointment.application.query.GetAppointmentByIdQuery;
import com.example.nails_studio.modules.appointment.application.query.GetAllAppointmentsQuery;
import com.example.nails_studio.modules.appointment.application.query.handler.GetAppointmentByIdQueryHandler;
import com.example.nails_studio.modules.appointment.application.query.handler.GetAllAppointmentsQueryHandler;
import com.example.nails_studio.modules.appointment.contracts.AppointmentDto;
import com.example.nails_studio.modules.appointment.domain.enums.AppointmentStatus;
import com.example.nails_studio.modules.appointment.domain.model.Appointment;
import com.example.nails_studio.modules.appointment.presentation.mapper.AppointmentDtoMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    private final CreateAppointmentCommandHandler createAppointmentCommandHandler;
    private final UpdateAppointmentCommandHandler updateAppointmentCommandHandler;
    private final DeleteAppointmentCommandHandler deleteAppointmentCommandHandler;
    private final GetAppointmentByIdQueryHandler getAppointmentByIdQueryHandler;
    private final GetAllAppointmentsQueryHandler getAllAppointmentsQueryHandler;
    private final AppointmentDtoMapper appointmentDtoMapper;

    public AppointmentController(CreateAppointmentCommandHandler createAppointmentCommandHandler,
                                UpdateAppointmentCommandHandler updateAppointmentCommandHandler,
                                DeleteAppointmentCommandHandler deleteAppointmentCommandHandler,
                                GetAppointmentByIdQueryHandler getAppointmentByIdQueryHandler,
                                GetAllAppointmentsQueryHandler getAllAppointmentsQueryHandler,
                                AppointmentDtoMapper appointmentDtoMapper) {
        this.createAppointmentCommandHandler = createAppointmentCommandHandler;
        this.updateAppointmentCommandHandler = updateAppointmentCommandHandler;
        this.deleteAppointmentCommandHandler = deleteAppointmentCommandHandler;
        this.getAppointmentByIdQueryHandler = getAppointmentByIdQueryHandler;
        this.getAllAppointmentsQueryHandler = getAllAppointmentsQueryHandler;
        this.appointmentDtoMapper = appointmentDtoMapper;
    }

    @PostMapping
    public ResponseEntity<AppointmentDto> createAppointment(@RequestBody AppointmentDto appointmentDto) {
        try {
            LocalDateTime dateTime = LocalDateTime.parse(appointmentDto.getDateTime());
            CreateAppointmentCommand command = new CreateAppointmentCommand(
                appointmentDto.getClientId(),
                appointmentDto.getServiceId(),
                dateTime
            );
            Appointment appointment = createAppointmentCommandHandler.handle(command);
            return new ResponseEntity<>(appointmentDtoMapper.toDto(appointment), HttpStatus.CREATED);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentDto> getAppointmentById(@PathVariable Long id) {
        GetAppointmentByIdQuery query = new GetAppointmentByIdQuery(id);
        return getAppointmentByIdQueryHandler.handle(query)
            .map(appointmentDtoMapper::toDto)
            .map(appointmentDto -> new ResponseEntity<>(appointmentDto, HttpStatus.OK))
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<List<AppointmentDto>> getAllAppointments() {
        GetAllAppointmentsQuery query = new GetAllAppointmentsQuery();
        List<AppointmentDto> appointments = getAllAppointmentsQueryHandler.handle(query).stream()
            .map(appointmentDtoMapper::toDto)
            .collect(Collectors.toList());
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppointmentDto> updateAppointment(@PathVariable Long id, @RequestBody AppointmentDto appointmentDto) {
        try {
            LocalDateTime dateTime = LocalDateTime.parse(appointmentDto.getDateTime());
            AppointmentStatus status = AppointmentStatus.valueOf(appointmentDto.getStatus());
            UpdateAppointmentCommand command = new UpdateAppointmentCommand(
                id,
                appointmentDto.getClientId(),
                appointmentDto.getServiceId(),
                dateTime,
                appointmentDto.getResponse(),
                status
            );
            Appointment updatedAppointment = updateAppointmentCommandHandler.handle(command);
            return new ResponseEntity<>(appointmentDtoMapper.toDto(updatedAppointment), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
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

