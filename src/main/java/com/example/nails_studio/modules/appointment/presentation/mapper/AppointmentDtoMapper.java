package com.example.nails_studio.modules.appointment.presentation.mapper;

import com.example.nails_studio.modules.appointment.domain.model.Appointment;
import com.example.nails_studio.modules.appointment.contracts.AppointmentDto;
import org.springframework.stereotype.Component;

@Component
public class AppointmentDtoMapper {
    public AppointmentDto toDto(Appointment appointment) {
        return new AppointmentDto(
            appointment.getId(),
            appointment.getClientReference().getClientId(),
            appointment.getService().getId(),
            appointment.getDateTime().toString(),
            appointment.getResponse(),
            appointment.getStatus().name()
        );
    }
}

