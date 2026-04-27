package com.example.nails_studio.application.command.studios.handler;

import com.example.nails_studio.application.command.studios.UpdateStudioCommand;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.StudioRepository;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
public class UpdateStudioCommandHandler {

    private final StudioRepository studioRepository;

    public UpdateStudioCommandHandler(StudioRepository studioRepository) {
        this.studioRepository = studioRepository;
    }

    public Studio handle(UpdateStudioCommand command) {
        Studio existingStudio = studioRepository.findById(command.getId())
                .orElseThrow(() -> new NoSuchElementException("Studio not found with ID: " + command.getId()));

        existingStudio.setAddress(command.getAddress());
        existingStudio.setWorkingHours(command.getWorkingHours());
        existingStudio.setPhoneNumber(command.getPhoneNumber());

        return studioRepository.save(existingStudio);
    }
}
