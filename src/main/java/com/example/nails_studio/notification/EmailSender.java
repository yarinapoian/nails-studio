package com.example.nails_studio.notification;

public interface EmailSender {
    void sendEmail(String to, String subject, String body);
}
