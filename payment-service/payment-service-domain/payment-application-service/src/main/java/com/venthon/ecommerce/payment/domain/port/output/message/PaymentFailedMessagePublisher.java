package com.venthon.ecommerce.payment.domain.port.output.message;

import com.venthon.ecommerce.domain.event.publisher.DomainEventPublisher;
import com.venthon.ecommerce.domain.event.PaymentFailedEvent;

public interface PaymentFailedMessagePublisher extends DomainEventPublisher<PaymentFailedEvent> {
}
