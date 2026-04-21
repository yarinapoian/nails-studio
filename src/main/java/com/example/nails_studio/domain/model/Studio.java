package com.example.nails_studio.domain.model;

public class Studio {
    private Long id;
    private String address;
    private String workingHours;
    private String phoneNumber;

    public Studio(Long id, String address, String workingHours, String phoneNumber) {
        this.id = id;
        this.address = address;
        this.workingHours = workingHours;
        this.phoneNumber = phoneNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(String workingHours) {
        this.workingHours = workingHours;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
