package com.example.nails_studio.application.command.appointments;

public class DeleteAppointmentCommand {
    private Long id;

    public DeleteAppointmentCommand(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
