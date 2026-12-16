package com.venthon.ecommerce.domain.usecase;

import com.venthon.ecommerce.domain.dto.CompleteOrderPaymentCommand;
import com.venthon.ecommerce.domain.entity.Order;
import com.venthon.ecommerce.domain.event.OrderPaidEvent;
import com.venthon.ecommerce.domain.exception.OrderDomainException;
import com.venthon.ecommerce.domain.port.output.repository.OrderRepository;
import com.venthon.ecommerce.domain.service.OrderDomainService;
import com.venthon.ecommerce.domain.valueobject.OrderId;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
@RequiredArgsConstructor
public class CompleteOrderPaymentUseCase {

    private final OrderRepository orderRepository;
    private final OrderDomainService orderDomainService;

    public void execute(CompleteOrderPaymentCommand completeOrderPaymentCommand) {
        log.info("Complete order payment");
        Order order = orderRepository.findById(new OrderId(UUID.fromString(completeOrderPaymentCommand.orderId())))
                .orElseThrow(() -> new OrderDomainException("Order could not be found!"));
        OrderPaidEvent orderPaidEvent = orderDomainService.payOrder(order);
        log.info("Order paid event: {}", orderPaidEvent);
        orderRepository.saveOrder(order);
    }

}
