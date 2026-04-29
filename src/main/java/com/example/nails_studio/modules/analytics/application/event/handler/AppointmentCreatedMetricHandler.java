package com.example.nails_studio.modules.analytics.application.event.handler;

import com.example.nails_studio.modules.appointment.contracts.AppointmentCreatedEvent;
import com.example.nails_studio.modules.analytics.infrastructure.persistence.AppointmentMetricJpaEntity;
import com.example.nails_studio.modules.analytics.infrastructure.persistence.AppointmentMetricJpaRepository;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class AppointmentCreatedMetricHandler {
    private final AppointmentMetricJpaRepository metricRepository;

    public AppointmentCreatedMetricHandler(AppointmentMetricJpaRepository metricRepository) {
        this.metricRepository = metricRepository;
    }

    @EventListener
    @Async
    public void handleAppointmentCreated(AppointmentCreatedEvent event) {
        AppointmentMetricJpaEntity metric = new AppointmentMetricJpaEntity(
            event.getAppointmentId(),
            event.getClientId(),
            event.getServiceName(),
            event.getAppointmentTime(),
            "PLANNED"
        );
        metricRepository.save(metric);
    }
}

