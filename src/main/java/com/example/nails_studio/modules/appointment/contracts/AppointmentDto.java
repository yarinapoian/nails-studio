package com.example.nails_studio.modules.appointment.contracts;

public class AppointmentDto {
    private Long id;
    private Long clientId;
    private Long serviceId;
    private String dateTime;
    private String response;
    private String status;

    public AppointmentDto(Long id, Long clientId, Long serviceId, String dateTime, String response, String status) {
        this.id = id;
        this.clientId = clientId;
        this.serviceId = serviceId;
        this.dateTime = dateTime;
        this.response = response;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getClientId() {
        return clientId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String getResponse() {
        return response;
    }

    public String getStatus() {
        return status;
    }
}

