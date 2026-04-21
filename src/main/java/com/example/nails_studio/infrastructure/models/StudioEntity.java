package com.example.nails_studio.infrastructure.models;

import jakarta.persistence.*;

@Entity
@Table(name = "studios")
public class StudioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studio_id;
    private String address;
    @Column(name = "working_hours")
    private String workingHours;
    @Column(name = "phone_number")
    private String phoneNumber;

    public Long getStudio_id() {
        return this.studio_id;
    }
    public void setStudio_id(long newStudio_id) {
        this.studio_id = newStudio_id;
    }

    public String getAddress() {
        return this.address;
    }
    public void setAddress(String newAddress) {
        this.address = newAddress;
    }

    public String getWorkingHours() {
        return this.workingHours;
    }
    public void setWorkingHours(String newWorking_hours) {
        this.workingHours = newWorking_hours;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }
    public void setPhoneNumber(String newPhone_number) {
        this.phoneNumber = newPhone_number;
    }

    public StudioEntity() {}
}
