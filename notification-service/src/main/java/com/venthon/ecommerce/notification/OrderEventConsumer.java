package com.venthon.ecommerce.notification;


import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import static java.lang.IO.*;

@Component
@RequiredArgsConstructor
public class OrderEventConsumer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @KafkaListener(
            topics = "order-event-topic",
            groupId = "${spring.application.name}"
    )
    public void listen(String payload) {
        print("Order event received");
        print("Order event payload:" + payload);
        kafkaTemplate.send("first-topic", payload);
    }

}