package com.example.nails_studio.application.command.studios;

public class CreateStudioCommand {
    private String address;
    private String workingHours;
    private String phoneNumber;

    public CreateStudioCommand(String address, String workingHours, String phoneNumber) {
        this.address = address;
        this.workingHours = workingHours;
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public String getWorkingHours() {
        return workingHours;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
