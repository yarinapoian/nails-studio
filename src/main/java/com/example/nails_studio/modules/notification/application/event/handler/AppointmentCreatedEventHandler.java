package com.example.nails_studio.modules.notification.application.event.handler;

import com.example.nails_studio.modules.appointment.contracts.AppointmentCreatedEvent;
import com.example.nails_studio.modules.appointment.infrastructure.acl.ClientAcl;
import com.example.nails_studio.modules.notification.infrastructure.email.EmailSender;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class AppointmentCreatedEventHandler {
    private final EmailSender emailSender;
    private final ClientAcl clientAcl;

    public AppointmentCreatedEventHandler(EmailSender emailSender, ClientAcl clientAcl) {
        this.emailSender = emailSender;
        this.clientAcl = clientAcl;
    }

    @EventListener
    @Async
    public void handleAppointmentCreated(AppointmentCreatedEvent event) {
        String clientEmail = clientAcl.getClientEmail(event.getClientId());
        String clientName = clientAcl.getClientName(event.getClientId());
        
        String subject = "Appointment Confirmation";
        String body = String.format("Dear %s, your appointment for service %s on %s has been confirmed.",
            clientName, event.getServiceName(), event.getAppointmentTime());
        
        emailSender.sendEmail(clientEmail, subject, body);
    }
}

