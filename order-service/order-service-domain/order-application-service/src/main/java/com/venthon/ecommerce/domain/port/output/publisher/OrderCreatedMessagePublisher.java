package com.venthon.ecommerce.domain.port.output.publisher;

import com.venthon.ecommerce.domain.event.publisher.DomainEventPublisher;
import com.venthon.ecommerce.domain.event.OrderCreatedEvent;

public interface OrderCreatedMessagePublisher
        extends DomainEventPublisher<OrderCreatedEvent> {

}