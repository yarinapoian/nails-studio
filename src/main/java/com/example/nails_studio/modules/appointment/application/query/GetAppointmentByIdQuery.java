package com.example.nails_studio.modules.appointment.application.query;

import java.time.LocalDateTime;

public class GetAppointmentByIdQuery {
    private final Long id;

    public GetAppointmentByIdQuery(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}

