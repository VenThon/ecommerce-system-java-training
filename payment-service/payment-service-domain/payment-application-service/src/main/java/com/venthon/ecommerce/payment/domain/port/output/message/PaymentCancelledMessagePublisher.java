package com.venthon.ecommerce.payment.domain.port.output.message;

import com.venthon.ecommerce.domain.event.PaymentCancelledEvent;
import com.venthon.ecommerce.domain.event.publisher.DomainEventPublisher;

public interface PaymentCancelledMessagePublisher extends DomainEventPublisher<PaymentCancelledEvent> {
}
