package com.venthon.ecommerce.domain.event.publisher;

import com.venthon.ecommerce.domain.event.DomainEvent;

public interface DomainEventPublisher<T extends DomainEvent> {
    void publish(T domainEvent);
}