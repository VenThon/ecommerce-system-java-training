package com.venthon.ecommerce.payment.persistence.payment.adapter;


import com.venthon.ecommerce.domain.entity.Payment;
import com.venthon.ecommerce.payment.domain.port.output.repository.PaymentRepository;
import com.venthon.ecommerce.payment.persistence.creditentry.mapper.PaymentPersistenceMapper;
import com.venthon.ecommerce.payment.persistence.creditentry.repository.PaymentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PaymentRepositoryImpl implements PaymentRepository {

    private final PaymentJpaRepository paymentJpaRepository;
    private final PaymentPersistenceMapper paymentPersistenceMapper;

    @Override
    public Payment save(Payment payment) {
        return paymentPersistenceMapper
                .paymentEntityToPayment(paymentJpaRepository
                        .save(paymentPersistenceMapper.paymentToPaymentEntity(payment)));
    }

    @Override
    public Optional<Payment> findByOrderId(UUID orderId) {
        return paymentJpaRepository.findByOrderId(orderId)
                .map(paymentPersistenceMapper::paymentEntityToPayment);
    }
}
