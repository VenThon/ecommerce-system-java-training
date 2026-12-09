package com.venthon.ecommerce.payment.domain.port.output.repository;

import com.venthon.ecommerce.domain.entity.Payment;

import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository {
    Payment savePayment(Payment payment);
    Optional<Payment> findByOrderId(UUID orderId);

}
