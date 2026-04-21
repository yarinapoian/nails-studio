package com.example.nails_studio.application.usecase.studios;

import com.example.nails_studio.domain.factory.DomainFactory;
import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.StudioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class CreateStudioUseCase {

    private final StudioRepository studioRepository;
    private final DomainFactory domainFactory;

    public Studio createStudio(String address, String workingHours, String phoneNumber) {
        Studio studio = domainFactory.createStudio(null, address, workingHours, phoneNumber);
        return studioRepository.save(studio);
    }
}
