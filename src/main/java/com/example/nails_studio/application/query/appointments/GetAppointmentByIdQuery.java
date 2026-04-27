package com.example.nails_studio.application.query.appointments;

public class GetAppointmentByIdQuery {
    private Long appointmentId;

    public GetAppointmentByIdQuery(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Long getAppointmentId() {
        return appointmentId;
    }
}
