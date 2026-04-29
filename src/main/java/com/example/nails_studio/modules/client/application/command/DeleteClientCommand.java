package com.example.nails_studio.modules.client.application.command;

public class DeleteClientCommand {
    private final Long id;

    public DeleteClientCommand(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}

