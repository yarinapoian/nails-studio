package com.example.nails_studio.infrastructure.repository;

import com.example.nails_studio.infrastructure.models.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaAppointmentRepository extends JpaRepository<AppointmentEntity, Long> {
}
