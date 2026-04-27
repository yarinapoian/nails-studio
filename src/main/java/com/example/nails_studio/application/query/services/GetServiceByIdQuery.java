package com.example.nails_studio.application.query.services;

public class GetServiceByIdQuery {
    private Long serviceId;

    public GetServiceByIdQuery(Long serviceId) {
        this.serviceId = serviceId;
    }

    public Long getServiceId() {
        return serviceId;
    }
}
