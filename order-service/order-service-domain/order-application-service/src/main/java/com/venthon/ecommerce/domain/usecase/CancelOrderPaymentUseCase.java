package com.venthon.ecommerce.domain.usecase;

import com.venthon.ecommerce.domain.dto.CancelOrderPaymentCommand;
import com.venthon.ecommerce.domain.entity.Order;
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
public class CancelOrderPaymentUseCase {

    private final OrderRepository orderRepository;
    private final OrderDomainService orderDomainService;

    public void execute(CancelOrderPaymentCommand cancelOrderPaymentCommand) {
        log.info("Cancel order payment: {}", cancelOrderPaymentCommand);
        Order order = orderRepository.findById(new OrderId(UUID.fromString(cancelOrderPaymentCommand.orderId())))
                .orElseThrow(() -> new OrderDomainException("Order could not be found!"));
        orderDomainService.cancelOrder(order, cancelOrderPaymentCommand.failureMessages());
        orderRepository.saveOrder(order);
        log.info("Order with id: {} is cancelled", order.getId().value());
    }

}
