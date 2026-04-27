package com.example.nails_studio.application.query.clients;

public class GetClientByIdQuery {
    private Long clientId;

    public GetClientByIdQuery(Long clientId) {
        this.clientId = clientId;
    }

    public Long getClientId() {
        return clientId;
    }
}
