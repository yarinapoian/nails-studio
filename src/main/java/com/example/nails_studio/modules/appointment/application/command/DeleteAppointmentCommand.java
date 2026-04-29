package com.example.nails_studio.modules.appointment.application.command;

public class DeleteAppointmentCommand {
    private final Long id;

    public DeleteAppointmentCommand(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}

