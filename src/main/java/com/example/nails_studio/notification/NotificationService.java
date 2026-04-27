package com.example.nails_studio.notification;

import com.example.nails_studio.domain.model.Appointment;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class NotificationService {

    private final EmailSender emailSender;

    public void sendAppointmentConfirmation(Appointment appointment) {
        String to = appointment.getClient().getEmail();
        String subject = "Appointment Confirmation";
        String body = String.format("Dear client, your appointment for service %s on %s has been confirmed.",
                appointment.getService().getName(), appointment.getDateTime().toString());
        emailSender.sendEmail(to, subject, body);
    }

    public void sendAppointmentUpdateNotification(Appointment appointment) {
        String to = appointment.getClient().getEmail();
        String subject = "Appointment Update";
        String body = String.format("Dear client, your appointment for service %s on %s has been updated. New status: %s",
                appointment.getService().getName(), appointment.getDateTime().toString(), appointment.getStatus().name());
        emailSender.sendEmail(to, subject, body);
    }
}
