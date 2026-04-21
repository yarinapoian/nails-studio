package com.example.nails_studio.application.usecase.studios;

import com.example.nails_studio.domain.repository.StudioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class DeleteStudioUseCase {

    private final StudioRepository studioRepository;

    public void deleteStudioById(Long id) {
        studioRepository.deleteById(id);
    }
}
