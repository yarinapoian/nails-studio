package com.example.nails_studio.modules.client.application.command;

public class RegisterClientCommand {
    private final String fullName;
    private final String phoneNumber;
    private final String email;
    private final String note;

    public RegisterClientCommand(String fullName, String phoneNumber, String email, String note) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.note = note;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getNote() {
        return note;
    }
}

