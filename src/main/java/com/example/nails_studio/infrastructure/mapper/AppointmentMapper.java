package com.example.nails_studio.infrastructure.mapper;

import com.example.nails_studio.domain.model.Appointment;
import com.example.nails_studio.infrastructure.models.AppointmentEntity;
import org.springframework.stereotype.Component;

@Component
public class AppointmentMapper {

    private final ClientMapper clientMapper;
    private final ServiceMapper serviceMapper;

    public AppointmentMapper(ClientMapper clientMapper, ServiceMapper serviceMapper) {
        this.clientMapper = clientMapper;
        this.serviceMapper = serviceMapper;
    }

    public Appointment toDomain(AppointmentEntity appointmentEntity) {
        if (appointmentEntity == null) {
            return null;
        }
        return new Appointment(
                appointmentEntity.getAppointment_id(),
                clientMapper.toDomain(appointmentEntity.getClient()),
                serviceMapper.toDomain(appointmentEntity.getService()),
                appointmentEntity.getDateTime(),
                appointmentEntity.getResponse(),
                appointmentEntity.getStatus()
        );
    }

    public AppointmentEntity toEntity(Appointment appointment) {
        if (appointment == null) {
            return null;
        }
        AppointmentEntity appointmentEntity = new AppointmentEntity();
        appointmentEntity.setAppointment_id(appointment.getId());
        appointmentEntity.setClient(clientMapper.toEntity(appointment.getClient()));
        appointmentEntity.setService(serviceMapper.toEntity(appointment.getService()));
        appointmentEntity.setDateTime(appointment.getDateTime());
        appointmentEntity.setResponse(appointment.getResponse());
        appointmentEntity.setStatus(appointment.getStatus());
        return appointmentEntity;
    }
}
