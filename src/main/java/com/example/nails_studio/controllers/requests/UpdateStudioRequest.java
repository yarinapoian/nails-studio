package com.example.nails_studio.controllers.requests;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class UpdateStudioRequest {
    private String address;
    private String workingHours;
    private String phoneNumber;
    public void validate() {

        if(this.phoneNumber.length() != 10) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Телефон некоректний");
        }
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
}
