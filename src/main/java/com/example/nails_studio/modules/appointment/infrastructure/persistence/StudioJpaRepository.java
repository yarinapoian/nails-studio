package com.example.nails_studio.modules.appointment.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudioJpaRepository extends JpaRepository<StudioJpaEntity, Long> {}

