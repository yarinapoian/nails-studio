package com.example.nails_studio.notification;

import com.example.nails_studio.event.AppointmentUpdatedEvent;
import lombok.AllArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class AppointmentNotificationListener {

    private final NotificationService notificationService;

    @EventListener
    @Async
    public void handleAppointmentUpdate(AppointmentUpdatedEvent event) {
        notificationService.sendAppointmentUpdateNotification(event.getAppointment());
    }
}
