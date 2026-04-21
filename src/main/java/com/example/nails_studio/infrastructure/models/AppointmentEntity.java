package com.example.nails_studio.infrastructure.models;

import com.example.nails_studio.domain.enums.AppointmentStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class AppointmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointment_id;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientEntity client;

    @ManyToOne
    @JoinColumn(name = "service_id")
    private ServiceEntity service;

    @Column(name = "datetime")
    private LocalDateTime dateTime;
    private String response;
    private AppointmentStatus status;

    public ClientEntity getClient() {
        return client;
    }

    public void setClient(ClientEntity client) {
        this.client = client;
    }


    public ServiceEntity getService() {
        return service;
    }
    public void setService(ServiceEntity service) {
        this.service = service;
    }

    public Long getAppointment_id() {
        return this.appointment_id;
    }
    public void setAppointment_id(Long newAppointment_id) {
        this.appointment_id = newAppointment_id;
    }

    public LocalDateTime getDateTime() {
        return this.dateTime;
    }
    public void setDateTime(LocalDateTime newDateTime) {
        this.dateTime = newDateTime;
    }

    public String getResponse() {
        return this.response;
    }
    public void setResponse(String newResponse) {
        this.response = newResponse;
    }

    public AppointmentStatus getStatus() {
        return this.status;
    }
    public void setStatus(AppointmentStatus newStatus) {
        this.status = newStatus;
    }


    public AppointmentEntity() {}
}
