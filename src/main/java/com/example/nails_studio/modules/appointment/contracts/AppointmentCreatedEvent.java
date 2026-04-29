package com.example.nails_studio.modules.appointment.contracts;

import com.example.nails_studio.modules.shared.infrastructure.event.DomainEvent;

public class AppointmentCreatedEvent extends DomainEvent {
    private final Long appointmentId;
    private final Long clientId;
    private final String serviceName;
    private final String appointmentTime;

    public AppointmentCreatedEvent(String aggregateId, Long appointmentId, Long clientId, String serviceName, String appointmentTime) {
        super(aggregateId);
        this.appointmentId = appointmentId;
        this.clientId = clientId;
        this.serviceName = serviceName;
        this.appointmentTime = appointmentTime;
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
}

