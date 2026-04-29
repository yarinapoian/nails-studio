package com.example.nails_studio.modules.analytics.contracts;

public class AppointmentMetricDto {
    private Long appointmentId;
    private Long clientId;
    private String serviceName;
    private String appointmentTime;
    private String status;

    public AppointmentMetricDto(Long appointmentId, Long clientId, String serviceName,
                               String appointmentTime, String status) {
        this.appointmentId = appointmentId;
        this.clientId = clientId;
        this.serviceName = serviceName;
        this.appointmentTime = appointmentTime;
        this.status = status;
    }

    public Long getAppointmentId() { return appointmentId; }
    public Long getClientId() { return clientId; }
    public String getServiceName() { return serviceName; }
    public String getAppointmentTime() { return appointmentTime; }
    public String getStatus() { return status; }
}

