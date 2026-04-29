package com.example.nails_studio.modules.client.application.command;

public class UpdateClientCommand {
    private final Long id;
    private final String fullName;
    private final String phoneNumber;
    private final String email;
    private final String note;

    public UpdateClientCommand(Long id, String fullName, String phoneNumber, String email, String note) {
        this.id = id;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.note = note;
    }

    public Long getId() {
        return id;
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

