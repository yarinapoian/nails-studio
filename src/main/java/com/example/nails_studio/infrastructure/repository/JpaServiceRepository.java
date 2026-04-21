package com.example.nails_studio.infrastructure.repository;

import com.example.nails_studio.infrastructure.models.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaServiceRepository extends JpaRepository<ServiceEntity, Long> {
}
