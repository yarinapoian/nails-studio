package com.example.nails_studio.application.command.studios.handler;

import com.example.nails_studio.application.command.studios.DeleteStudioCommand;
import com.example.nails_studio.domain.repository.StudioRepository;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
public class DeleteStudioCommandHandler {

    private final StudioRepository studioRepository;

    public DeleteStudioCommandHandler(StudioRepository studioRepository) {
        this.studioRepository = studioRepository;
    }

    public void handle(DeleteStudioCommand command) {
        if (studioRepository.findById(command.getId()).isEmpty()) {
            throw new NoSuchElementException("Studio not found with ID: " + command.getId());
        }
        studioRepository.deleteById(command.getId());
    }
}
