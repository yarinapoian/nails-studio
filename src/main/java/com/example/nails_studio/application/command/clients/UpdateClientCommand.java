package com.example.nails_studio.application.command.clients;

public class UpdateClientCommand {
    private Long id;
    private String fullName;
    private String phoneNumber;
    private String email;
    private String note;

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
