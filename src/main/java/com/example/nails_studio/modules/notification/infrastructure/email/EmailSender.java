package com.example.nails_studio.modules.notification.infrastructure.email;

public interface EmailSender {
    void sendEmail(String to, String subject, String body);
}

