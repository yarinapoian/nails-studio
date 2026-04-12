package com.example.nails_studio.controllers.requests;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class CreateClientRequest {
    private String fullName;
    private String phoneNumber;
    private String email;
    private String note;
    public void validate() {
        if(this.phoneNumber.length() != 10) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Телефон некоректний");
        }
        if (this.email == null || !this.email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Email некоректний");
        }
    }
    public String getFullName() {
        return this.fullName;
    }
    public void setFullName(String newFullName) {
        this.fullName = newFullName;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }
    public void setPhoneNumber(String newPhone_number) {
        this.phoneNumber = newPhone_number;
    }

    public String getEmail() {
        return this.email;
    }
    public void setEmail(String newEmail) {
        this.email = newEmail;
    }

    public String getNote() {
        return this.note;
    }
    public void setNote(String newNote) {
        this.note = newNote;
    }
}
