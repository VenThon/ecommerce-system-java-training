package com.venthon.ecommerce.order.messaging.publisher;
import com.venthon.ecommerce.domain.event.OrderCreatedEvent;
import com.venthon.ecommerce.domain.port.output.publisher.OrderCreatedMessagePublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedRocketMQPublisher implements OrderCreatedMessagePublisher {
    @Override
    public void publish(OrderCreatedEvent domainEvent) {
        log.info("Order created event published: {}", domainEvent);
    }
}
