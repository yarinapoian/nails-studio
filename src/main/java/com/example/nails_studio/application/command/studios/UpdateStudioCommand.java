package com.example.nails_studio.application.command.studios;

public class UpdateStudioCommand {
    private Long id;
    private String address;
    private String workingHours;
    private String phoneNumber;

    public UpdateStudioCommand(Long id, String address, String workingHours, String phoneNumber) {
        this.id = id;
        this.address = address;
        this.workingHours = workingHours;
        this.phoneNumber = phoneNumber;
    }

    public Long getId() {
        return id;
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
