package com.example.nails_studio.modules.notification.application.event.handler;

import com.example.nails_studio.modules.appointment.contracts.AppointmentUpdatedEvent;
import com.example.nails_studio.modules.appointment.infrastructure.acl.ClientAcl;
import com.example.nails_studio.modules.notification.infrastructure.email.EmailSender;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class AppointmentUpdatedEventHandler {
    private final EmailSender emailSender;
    private final ClientAcl clientAcl;

    public AppointmentUpdatedEventHandler(EmailSender emailSender, ClientAcl clientAcl) {
        this.emailSender = emailSender;
        this.clientAcl = clientAcl;
    }

    @EventListener
    @Async
    public void handleAppointmentUpdated(AppointmentUpdatedEvent event) {
        String clientEmail = clientAcl.getClientEmail(event.getClientId());
        String clientName = clientAcl.getClientName(event.getClientId());
        
        String subject = "Appointment Update";
        String body = String.format("Dear %s, your appointment for service %s on %s has been updated. New status: %s",
            clientName, event.getServiceName(), event.getAppointmentTime(), event.getStatus());
        
        emailSender.sendEmail(clientEmail, subject, body);
    }
}

