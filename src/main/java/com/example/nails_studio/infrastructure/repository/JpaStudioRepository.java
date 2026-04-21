package com.example.nails_studio.infrastructure.repository;

import com.example.nails_studio.infrastructure.models.StudioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaStudioRepository extends JpaRepository<StudioEntity, Long> {
}
