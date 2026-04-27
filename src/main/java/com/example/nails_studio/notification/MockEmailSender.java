package com.example.nails_studio.notification;

import org.springframework.stereotype.Component;

@Component
public class MockEmailSender implements EmailSender {
    @Override
    public void sendEmail(String to, String subject, String body) {
        System.out.println("Simulating email sending:");
        System.out.println("To: " + to);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
        System.out.println("Email sent successfully (mock).");
    }
}
