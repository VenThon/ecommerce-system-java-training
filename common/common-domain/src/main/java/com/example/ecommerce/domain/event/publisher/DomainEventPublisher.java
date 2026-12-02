package com.example.ecommerce.domain.event.publisher;

import com.example.ecommerce.domain.event.DomainEvent;

public interface DomainEventPublisher<T extends DomainEvent> {
    void publish(T domainEvent);
}