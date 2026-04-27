package com.example.nails_studio.application.query.studios.handler;

import com.example.nails_studio.application.query.studios.GetStudioByIdQuery;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.StudioRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GetStudioByIdQueryHandler {

    private final StudioRepository studioRepository;

    public GetStudioByIdQueryHandler(StudioRepository studioRepository) {
        this.studioRepository = studioRepository;
    }

    public Optional<Studio> handle(GetStudioByIdQuery query) {
        return studioRepository.findById(query.getStudioId());
    }
}
