package com.example.nails_studio.infrastructure.models;

import jakarta.persistence.*;

@Entity
@Table(name = "clients")
public class ClientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long client_id;
    private String fullName;
    private String phoneNumber;
    private String email;
    private String note;

    public Long getClient_id() {
        return this.client_id;
    }
    public void setClient_id(long newClient_id) {
        this.client_id = newClient_id;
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
    public void setPhoneNumber(String newPhoneNumber) {
        this.phoneNumber = newPhoneNumber;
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

    public ClientEntity() {}
}
