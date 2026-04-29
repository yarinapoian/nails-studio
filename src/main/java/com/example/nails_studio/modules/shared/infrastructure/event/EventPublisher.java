package com.example.nails_studio.modules.shared.infrastructure.event;

public interface EventPublisher {
    void publish(DomainEvent event);
}

