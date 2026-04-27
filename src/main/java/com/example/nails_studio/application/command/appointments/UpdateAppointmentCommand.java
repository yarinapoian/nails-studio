package com.example.nails_studio.application.command.appointments;

import com.example.nails_studio.domain.enums.AppointmentStatus;

import java.time.LocalDateTime;

public class UpdateAppointmentCommand {
    private Long id;
    private Long clientId;
    private Long serviceId;
    private LocalDateTime appointmentTime;
    private String response;
    private AppointmentStatus status;

    public UpdateAppointmentCommand(Long id, Long clientId, Long serviceId, LocalDateTime appointmentTime, String response, AppointmentStatus status) {
        this.id = id;
        this.clientId = clientId;
        this.serviceId = serviceId;
        this.appointmentTime = appointmentTime;
        this.response = response;
        this.status = status;
    }

    public Long getId() {
        return id;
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

    public String getResponse() {
        return response;
    }

    public AppointmentStatus getStatus() {
        return status;
    }
}
