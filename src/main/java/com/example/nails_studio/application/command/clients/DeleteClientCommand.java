package com.example.nails_studio.application.command.clients;

public class DeleteClientCommand {
    private Long id;

    public DeleteClientCommand(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
