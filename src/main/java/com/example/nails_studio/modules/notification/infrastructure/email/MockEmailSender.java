package com.example.nails_studio.modules.notification.infrastructure.email;

import org.springframework.stereotype.Component;

@Component
public class MockEmailSender implements EmailSender {
    @Override
    public void sendEmail(String to, String subject, String body) {
        System.out.println("Sending email to: " + to);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
    }
}

