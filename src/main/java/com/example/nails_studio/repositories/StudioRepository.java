package com.example.nails_studio.repositories;

import com.example.nails_studio.models.Studio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudioRepository extends JpaRepository<Studio, Long> {
}
