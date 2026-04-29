package com.example.nails_studio.modules.appointment.infrastructure.persistence;

import jakarta.persistence.*;
import com.example.nails_studio.modules.appointment.domain.enums.AppointmentStatus;

@Entity
@Table(name = "appointments")
public class AppointmentJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long clientId;

    @Column(nullable = false)
    private Long serviceId;

    @Column(nullable = false)
    private String dateTime;

    private String response;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;

    public AppointmentJpaEntity() {}

    public AppointmentJpaEntity(Long id, Long clientId, Long serviceId, String dateTime, String response, AppointmentStatus status) {
        this.id = id;
        this.clientId = clientId;
        this.serviceId = serviceId;
        this.dateTime = dateTime;
        this.response = response;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }
    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }
    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }
    public AppointmentStatus getStatus() { return status; }
    public void setStatus(AppointmentStatus status) { this.status = status; }
}

