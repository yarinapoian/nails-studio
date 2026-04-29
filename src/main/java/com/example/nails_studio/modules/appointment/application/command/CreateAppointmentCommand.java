package com.example.nails_studio.modules.appointment.application.command;

import java.time.LocalDateTime;

public class CreateAppointmentCommand {
    private final Long clientId;
    private final Long serviceId;
    private final LocalDateTime appointmentTime;

    public CreateAppointmentCommand(Long clientId, Long serviceId, LocalDateTime appointmentTime) {
        this.clientId = clientId;
        this.serviceId = serviceId;
        this.appointmentTime = appointmentTime;
    }

    public Long getClientId() {
        return clientId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }
}

