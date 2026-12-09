package com.venthon.ecommerce.payment.persistence.creditentry.adapter;

import com.venthon.ecommerce.domain.valueobject.CustomerId;
import com.venthon.ecommerce.domain.entity.CreditEntry;
import com.venthon.ecommerce.payment.domain.port.output.repository.CreditEntityRepository;
import com.venthon.ecommerce.payment.persistence.entity.CreditEntryEntity;
import com.venthon.ecommerce.payment.persistence.creditentry.mapper.CreditEntryPersistenceMapper;
import com.venthon.ecommerce.payment.persistence.creditentry.repository.CreditEntryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CreditEntryRepositoryAdapter implements CreditEntityRepository {
    private final CreditEntryJpaRepository creditEntryJpaRepository;
    private final CreditEntryPersistenceMapper creditEntryPersistenceMapper;

    @Override
    public CreditEntry findByCustomerId(CustomerId customerId) {
        return creditEntryJpaRepository.findByCustomerId(customerId.value())
                .map(creditEntryPersistenceMapper::creditEntryEntityToCreditEntry)
                .orElse(null);
    }

    @Override
    public CreditEntry save(CreditEntry creditEntry) {
        CreditEntryEntity creditEntryEntity = creditEntryPersistenceMapper.creditEntryToCreditEntryEntity(creditEntry);
        CreditEntryEntity savedCreditEntryEntity = creditEntryJpaRepository.save(creditEntryEntity);
        return creditEntryPersistenceMapper.creditEntryEntityToCreditEntry(savedCreditEntryEntity);
    }
}
