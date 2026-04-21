package com.example.nails_studio.presentation.mapper;

import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.domain.model.Client;
import com.example.nails_studio.domain.model.Service;
import com.example.nails_studio.presentation.dto.AppointmentDto;
import org.springframework.stereotype.Component;

@Component
public class AppointmentDtoMapper {

    private final ClientDtoMapper clientDtoMapper;
    private final ServiceDtoMapper serviceDtoMapper;

    public AppointmentDtoMapper(ClientDtoMapper clientDtoMapper, ServiceDtoMapper serviceDtoMapper) {
        this.clientDtoMapper = clientDtoMapper;
        this.serviceDtoMapper = serviceDtoMapper;
    }

    public Appointment toDomain(AppointmentDto appointmentDto, Client client, Service service) {
        if (appointmentDto == null) {
            return null;
        }
        return new Appointment(
                appointmentDto.getId(),
                client,
                service,
                appointmentDto.getDateTime(),
                appointmentDto.getResponse(),
                appointmentDto.getStatus()
        );
    }

    public AppointmentDto toDto(Appointment appointment) {
        if (appointment == null) {
            return null;
        }
        AppointmentDto appointmentDto = new AppointmentDto();
        appointmentDto.setId(appointment.getId());
        appointmentDto.setClientId(appointment.getClient() != null ? appointment.getClient().getId() : null);
        appointmentDto.setServiceId(appointment.getService() != null ? appointment.getService().getId() : null);
        appointmentDto.setDateTime(appointment.getDateTime());
        appointmentDto.setResponse(appointment.getResponse());
        appointmentDto.setStatus(appointment.getStatus());
        return appointmentDto;
    }
}
