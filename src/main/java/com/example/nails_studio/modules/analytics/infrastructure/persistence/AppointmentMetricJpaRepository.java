package com.example.nails_studio.modules.analytics.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AppointmentMetricJpaRepository extends JpaRepository<AppointmentMetricJpaEntity, Long> {
    Optional<AppointmentMetricJpaEntity> findByAppointmentId(Long appointmentId);
}

