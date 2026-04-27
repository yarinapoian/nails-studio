package com.example.nails_studio.application.query.studios.handler;

import com.example.nails_studio.application.query.studios.GetAllStudiosQuery;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.StudioRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllStudiosQueryHandler {

    private final StudioRepository studioRepository;

    public GetAllStudiosQueryHandler(StudioRepository studioRepository) {
        this.studioRepository = studioRepository;
    }

    public List<Studio> handle(GetAllStudiosQuery query) {
        return studioRepository.findAll();
    }
}
