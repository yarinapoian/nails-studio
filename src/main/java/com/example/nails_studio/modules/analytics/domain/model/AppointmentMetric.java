package com.example.nails_studio.modules.analytics.domain.model;

public class AppointmentMetric {
    private Long id;
    private Long appointmentId;
    private Long clientId;
    private String serviceName;
    private String appointmentTime;
    private String status;
    private Long createdTimestamp;

    public AppointmentMetric(Long id, Long appointmentId, Long clientId, String serviceName, 
                            String appointmentTime, String status, Long createdTimestamp) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.clientId = clientId;
        this.serviceName = serviceName;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.createdTimestamp = createdTimestamp;
    }

    public Long getId() { return id; }
    public Long getAppointmentId() { return appointmentId; }
    public Long getClientId() { return clientId; }
    public String getServiceName() { return serviceName; }
    public String getAppointmentTime() { return appointmentTime; }
    public String getStatus() { return status; }
    public Long getCreatedTimestamp() { return createdTimestamp; }

    public void setStatus(String status) { this.status = status; }
}

