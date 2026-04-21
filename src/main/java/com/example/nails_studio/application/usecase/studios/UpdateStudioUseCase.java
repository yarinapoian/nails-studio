package com.example.nails_studio.application.usecase.studios;

import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.StudioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UpdateStudioUseCase {

    private final StudioRepository studioRepository;

    public Studio updateStudio(Studio studio) {
        return studioRepository.save(studio);
    }
}
