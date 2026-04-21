package com.example.nails_studio.infrastructure.repository;

import com.example.nails_studio.domain.model.Studio;
import com.example.nails_studio.domain.repository.StudioRepository;
import com.example.nails_studio.infrastructure.models.StudioEntity;
import com.example.nails_studio.infrastructure.mapper.StudioMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class StudioRepositoryImpl implements StudioRepository {

    private final JpaStudioRepository jpaStudioRepository;
    private final StudioMapper studioMapper;

    public StudioRepositoryImpl(JpaStudioRepository jpaStudioRepository, StudioMapper studioMapper) {
        this.jpaStudioRepository = jpaStudioRepository;
        this.studioMapper = studioMapper;
    }

    @Override
    public Optional<Studio> findById(Long id) {
        return jpaStudioRepository.findById(id).map(studioMapper::toDomain);
    }

    @Override
    public List<Studio> findAll() {
        return jpaStudioRepository.findAll().stream()
                .map(studioMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Studio save(Studio studio) {
        StudioEntity studioEntity = studioMapper.toEntity(studio);
        return studioMapper.toDomain(jpaStudioRepository.save(studioEntity));
    }

    @Override
    public void deleteById(Long id) {
        jpaStudioRepository.deleteById(id);
    }
}
