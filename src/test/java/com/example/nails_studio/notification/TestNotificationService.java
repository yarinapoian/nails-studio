package com.example.nails_studio.notification;

import com.example.nails_studio.domain.model.Appointment;

public class TestNotificationService extends NotificationService {

    public boolean sendAppointmentConfirmationCalled = false;
    public Appointment confirmedAppointment = null;

    public boolean sendAppointmentUpdateNotificationCalled = false;
    public Appointment updatedAppointment = null;

    public TestNotificationService(EmailSender emailSender) {
        super(emailSender);
    }

    @Override
    public void sendAppointmentConfirmation(Appointment appointment) {
        this.sendAppointmentConfirmationCalled = true;
        this.confirmedAppointment = appointment;
        super.sendAppointmentConfirmation(appointment);
    }

    @Override
    public void sendAppointmentUpdateNotification(Appointment appointment) {
        this.sendAppointmentUpdateNotificationCalled = true;
        this.updatedAppointment = appointment;
        super.sendAppointmentUpdateNotification(appointment);
    }

    public void reset() {
        this.sendAppointmentConfirmationCalled = false;
        this.confirmedAppointment = null;
        this.sendAppointmentUpdateNotificationCalled = false;
        this.updatedAppointment = null;
    }
}
