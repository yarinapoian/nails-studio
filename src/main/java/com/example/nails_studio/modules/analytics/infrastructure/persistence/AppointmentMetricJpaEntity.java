package com.example.nails_studio.modules.analytics.infrastructure.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "appointment_metrics")
public class AppointmentMetricJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long appointmentId;

    @Column(nullable = false)
    private Long clientId;

    @Column(nullable = false)
    private String serviceName;

    @Column(nullable = false)
    private String appointmentTime;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private Long createdTimestamp;

    public AppointmentMetricJpaEntity() {}

    public AppointmentMetricJpaEntity(Long appointmentId, Long clientId, String serviceName, 
                                     String appointmentTime, String status) {
        this.appointmentId = appointmentId;
        this.clientId = clientId;
        this.serviceName = serviceName;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.createdTimestamp = System.currentTimeMillis();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAppointmentId() { return appointmentId; }
    public Long getClientId() { return clientId; }
    public String getServiceName() { return serviceName; }
    public String getAppointmentTime() { return appointmentTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Long getCreatedTimestamp() { return createdTimestamp; }
}

