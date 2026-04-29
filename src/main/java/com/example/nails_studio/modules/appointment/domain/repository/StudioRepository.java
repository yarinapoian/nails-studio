package com.example.nails_studio.modules.appointment.domain.repository;

import com.example.nails_studio.modules.appointment.domain.model.Studio;
import java.util.Optional;
import java.util.List;

public interface StudioRepository {
    Studio save(Studio studio);
    Optional<Studio> findById(Long id);
    List<Studio> findAll();
    void deleteById(Long id);
}

