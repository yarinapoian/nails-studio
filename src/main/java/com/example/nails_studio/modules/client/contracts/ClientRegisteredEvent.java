package com.example.nails_studio.modules.client.contracts;

import com.example.nails_studio.modules.shared.infrastructure.event.DomainEvent;

public class ClientRegisteredEvent extends DomainEvent {
    private final String clientEmail;
    private final String clientName;

    public ClientRegisteredEvent(String clientId, String clientEmail, String clientName) {
        super(clientId);
        this.clientEmail = clientEmail;
        this.clientName = clientName;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public String getClientName() {
        return clientName;
    }
}

