package com.example.nails_studio.modules.appointment.domain.model;

import com.example.nails_studio.modules.appointment.domain.enums.AppointmentStatus;
import java.time.LocalDateTime;

public class ClientReference {
    private final Long clientId;

    public ClientReference(Long clientId) {
        this.clientId = clientId;
    }

    public Long getClientId() {
        return clientId;
    }
}

