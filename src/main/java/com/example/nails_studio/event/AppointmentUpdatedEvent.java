package com.example.nails_studio.event;

import com.example.nails_studio.domain.model.Appointment;
import org.springframework.context.ApplicationEvent;

public class AppointmentUpdatedEvent extends ApplicationEvent {
    private final Appointment appointment;

    public AppointmentUpdatedEvent(Object source, Appointment appointment) {
        super(source);
        this.appointment = appointment;
    }

    public Appointment getAppointment() {
        return appointment;
    }
}
