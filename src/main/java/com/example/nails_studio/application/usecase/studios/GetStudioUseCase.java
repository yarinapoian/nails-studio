package com.example.nails_studio.application.usecase.studios;

import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.StudioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class GetStudioUseCase {

    private final StudioRepository studioRepository;

    public Optional<Studio> getStudioById(Long id) {
        return studioRepository.findById(id);
    }

    public List<Studio> getAllStudios() {
        return studioRepository.findAll();
    }
}
