package com.example.nails_studio.application.command.appointments;

import java.time.LocalDateTime;

public class CreateAppointmentCommand {
    private Long clientId;
    private Long serviceId;
    private LocalDateTime appointmentTime;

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
