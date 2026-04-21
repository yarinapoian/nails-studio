package com.example.nails_studio.domain.repository;

import com.example.nails_studio.domain.model.Studio;

import java.util.List;
import java.util.Optional;

public interface StudioRepository {
    Optional<Studio> findById(Long id);
    List<Studio> findAll();
    Studio save(Studio studio);
    void deleteById(Long id);
}
