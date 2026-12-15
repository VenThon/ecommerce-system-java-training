package com.venthon.ecommerce.payment.domain.port.output.repository;

import com.venthon.ecommerce.domain.valueobject.CustomerId;
import com.venthon.ecommerce.domain.entity.CreditEntry;

import java.util.Optional;

public interface CreditEntityRepository  {
    CreditEntry save(CreditEntry creditEntry);

    Optional<CreditEntry> findByCustomerId(CustomerId customerId);
}
