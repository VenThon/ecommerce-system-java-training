package com.venthon.ecommerce.payment.persistence.creditentry.adapter;

import com.venthon.ecommerce.domain.entity.CreditHistory;
import com.venthon.ecommerce.payment.domain.port.output.repository.CreditHistoryRepository;
import com.venthon.ecommerce.payment.persistence.entity.CreditHistoryEntity;
import com.venthon.ecommerce.payment.persistence.creditentry.mapper.CreditHistoryPersistenceMapper;
import com.venthon.ecommerce.payment.persistence.creditentry.repository.CreditHistoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CreditHistoryRepositoryAdapter implements CreditHistoryRepository {
    private final CreditHistoryJpaRepository creditHistoryJpaRepository;
    private final CreditHistoryPersistenceMapper creditHistoryPersistenceMapper;

    @Override
    public CreditHistory save(CreditHistory creditHistory) {
        CreditHistoryEntity creditHistoryEntity =
                creditHistoryPersistenceMapper.creditHistoryToCreditHistoryEntity(creditHistory);
        CreditHistoryEntity savedCreditHistoryEntity = creditHistoryJpaRepository.save(creditHistoryEntity);
        return creditHistoryPersistenceMapper.creditHistoryEntityToCreditHistory(savedCreditHistoryEntity);
    }
}
