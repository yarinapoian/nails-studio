package com.example.nails_studio.modules.notification.application.event.handler;

import com.example.nails_studio.modules.client.contracts.ClientRegisteredEvent;
import com.example.nails_studio.modules.notification.infrastructure.email.EmailSender;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class ClientRegisteredEventHandler {
    private final EmailSender emailSender;

    public ClientRegisteredEventHandler(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    @EventListener
    @Async
    public void handleClientRegistered(ClientRegisteredEvent event) {
        String subject = "Welcome to Nails Studio";
        String body = String.format("Dear %s, welcome to our nails studio! We're excited to serve you.",
            event.getClientName());

        emailSender.sendEmail(event.getClientEmail(), subject, body);
    }
}

