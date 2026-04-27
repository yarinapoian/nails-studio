package com.example.nails_studio.application.command.services;

public class DeleteServiceCommand {
    private Long id;

    public DeleteServiceCommand(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
