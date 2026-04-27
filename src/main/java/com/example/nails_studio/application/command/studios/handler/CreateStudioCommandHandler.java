package com.example.nails_studio.application.command.studios.handler;

import com.example.nails_studio.application.command.studios.CreateStudioCommand;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.StudioRepository;
import com.example.nails_studio.domain.factory.DomainFactory;
import org.springframework.stereotype.Component;

@Component
public class CreateStudioCommandHandler {

    private final StudioRepository studioRepository;
    private final DomainFactory domainFactory;

    public CreateStudioCommandHandler(StudioRepository studioRepository, DomainFactory domainFactory) {
        this.studioRepository = studioRepository;
        this.domainFactory = domainFactory;
    }

    public Studio handle(CreateStudioCommand command) {
        Studio studio = domainFactory.createStudio(
                null,
                command.getAddress(),
                command.getWorkingHours(),
                command.getPhoneNumber()
        );

        return studioRepository.save(studio);
    }
}
