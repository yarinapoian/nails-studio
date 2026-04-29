package com.example.nails_studio.modules.appointment.contracts;

import com.example.nails_studio.modules.shared.infrastructure.event.DomainEvent;

public class AppointmentUpdatedEvent extends DomainEvent {
    private final Long appointmentId;
    private final Long clientId;
    private final String serviceName;
    private final String appointmentTime;
    private final String status;

    public AppointmentUpdatedEvent(String aggregateId, Long appointmentId, Long clientId, String serviceName,
                                  String appointmentTime, String status) {
        super(aggregateId);
        this.appointmentId = appointmentId;
        this.clientId = clientId;
        this.serviceName = serviceName;
        this.appointmentTime = appointmentTime;
        this.status = status;
    }

    public Long getAppointmentId() {
        return appointmentId;
    }

    public Long getClientId() {
        return clientId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public String getStatus() {
        return status;
    }
}

