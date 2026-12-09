package com.venthon.ecommerce.payment.domain.port.output.repository;

import com.venthon.ecommerce.domain.valueobject.CustomerId;
import com.venthon.ecommerce.domain.entity.CreditEntry;

public interface CreditEntityRepository  {
    CreditEntry findByCustomerId(CustomerId customerId);

    CreditEntry save(CreditEntry creditEntry);
}
