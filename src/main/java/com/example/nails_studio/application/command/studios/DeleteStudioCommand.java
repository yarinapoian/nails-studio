package com.example.nails_studio.application.command.studios;

public class DeleteStudioCommand {
    private Long id;

    public DeleteStudioCommand(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
