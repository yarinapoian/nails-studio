package com.example.nails_studio.modules.appointment.domain.model;

import com.example.nails_studio.modules.appointment.domain.enums.AppointmentStatus;
import java.time.LocalDateTime;

public class Appointment {
    private Long id;
    private ClientReference clientReference;
    private Service service;
    private LocalDateTime dateTime;
    private String response;
    private AppointmentStatus status;

    public Appointment(Long id, ClientReference clientReference, Service service, LocalDateTime dateTime,
                      String response, AppointmentStatus status) {
        this.id = id;
        this.clientReference = clientReference;
        this.service = service;
        this.dateTime = dateTime;
        this.response = response;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ClientReference getClientReference() {
        return clientReference;
    }

    public void setClientReference(ClientReference clientReference) {
        this.clientReference = clientReference;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }
}

