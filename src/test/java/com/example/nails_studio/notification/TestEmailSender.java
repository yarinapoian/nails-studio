package com.example.nails_studio.notification;

public class TestEmailSender implements EmailSender {
    public String lastTo;
    public String lastSubject;
    public String lastBody;
    public boolean sendEmailCalled = false;

    @Override
    public void sendEmail(String to, String subject, String body) {
        this.lastTo = to;
        this.lastSubject = subject;
        this.lastBody = body;
        this.sendEmailCalled = true;
        System.out.println("TestEmailSender: Sending email to " + to);
    }

    public void reset() {
        this.lastTo = null;
        this.lastSubject = null;
        this.lastBody = null;
        this.sendEmailCalled = false;
    }
}
