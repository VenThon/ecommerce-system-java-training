package com.venthon.ecommerce.payment.domain.port.output.repository;

import com.venthon.ecommerce.domain.entity.CreditHistory;
import com.venthon.ecommerce.domain.valueobject.CustomerId;

import java.util.List;
import java.util.Optional;

public interface CreditHistoryRepository {
    CreditHistory save(CreditHistory creditHistory);
    Optional<List<CreditHistory>> findByCustomerId(CustomerId customerId);
}
