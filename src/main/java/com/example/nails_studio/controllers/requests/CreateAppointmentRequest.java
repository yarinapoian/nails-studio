package com.example.nails_studio.controllers.requests;

import com.example.nails_studio.enums.AppointmentStatus;

import java.time.LocalDateTime;

public class CreateAppointmentRequest {
    private String response;
    private LocalDateTime dateTime;
    private AppointmentStatus status;
    private Long service_id;
    private Long client_id;

    public String getResponse() {
        return response;
    }
    public void setResponse(String newResponse) {
        this.response = newResponse;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }
    public void setDateTime(LocalDateTime newDateTime) {
        this.dateTime = newDateTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }
    public void setStatus(AppointmentStatus newStatus) {
        this.status = newStatus;
    }

    public Long getService_id() {
        return service_id;
    }
    public void setService_id(Long newService_id) {
        this.service_id = newService_id;
    }

    public Long getClient_id() {
        return client_id;
    }
    public void setClient_id(Long newClient_id) {
        this.client_id = newClient_id;
    }
}
