package com.example.nails_studio.application.command.clients;

public class CreateClientCommand {
    private String fullName;
    private String phoneNumber;
    private String email;
    private String note;

    public CreateClientCommand(String fullName, String phoneNumber, String email, String note) {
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
