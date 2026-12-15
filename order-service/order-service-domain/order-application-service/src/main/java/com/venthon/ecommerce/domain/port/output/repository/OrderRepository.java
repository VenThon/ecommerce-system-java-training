package com.venthon.ecommerce.domain.port.output.repository;

import com.venthon.ecommerce.domain.entity.Order;
import com.venthon.ecommerce.domain.valueobject.OrderId;

import java.util.Optional;

public interface OrderRepository {

    Order saveOrder(Order order);

    Optional<Order> findById(OrderId orderId);
}
