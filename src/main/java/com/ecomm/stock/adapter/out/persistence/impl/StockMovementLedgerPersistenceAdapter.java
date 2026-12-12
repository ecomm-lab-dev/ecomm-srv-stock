package com.ecomm.stock.adapter.out.persistence.impl;

import com.ecomm.stock.domain.model.StockMovementLedger;
import com.ecomm.stock.adapter.out.persistence.mapper.StockMovementLedgerPersistenceMapper;
import com.ecomm.stock.adapter.out.persistence.repository.StockMovementLedgerJpaRepository;
import com.ecomm.stock.port.out.StockMovementLedgerRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StockMovementLedgerPersistenceAdapter implements StockMovementLedgerRepositoryPort {

    private final StockMovementLedgerJpaRepository ledgerJpaRepository;

    @Override
    public List<StockMovementLedger> findByProductId(UUID productId) {
        return ledgerJpaRepository.findByProductIdOrderByMovementDateAsc(productId).stream()
                .map(StockMovementLedgerPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<StockMovementLedger> findByReservationId(UUID reservationId) {
        return ledgerJpaRepository.findByReservationIdOrderByMovementDateAsc(reservationId).stream()
                .map(StockMovementLedgerPersistenceMapper::toDomain)
                .toList();
    }
}
