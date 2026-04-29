package com.example.nails_studio.modules.analytics.application.event.handler;

import com.example.nails_studio.modules.appointment.contracts.AppointmentUpdatedEvent;
import com.example.nails_studio.modules.analytics.infrastructure.persistence.AppointmentMetricJpaEntity;
import com.example.nails_studio.modules.analytics.infrastructure.persistence.AppointmentMetricJpaRepository;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class AppointmentUpdatedMetricHandler {
    private final AppointmentMetricJpaRepository metricRepository;

    public AppointmentUpdatedMetricHandler(AppointmentMetricJpaRepository metricRepository) {
        this.metricRepository = metricRepository;
    }

    @EventListener
    @Async
    public void handleAppointmentUpdated(AppointmentUpdatedEvent event) {
        metricRepository.findByAppointmentId(event.getAppointmentId())
            .ifPresent(metric -> {
                metric.setStatus(event.getStatus());
                metricRepository.save(metric);
            });
    }
}

