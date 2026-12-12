package com.ecomm.stock.adapter.out.persistence.impl;

import com.ecomm.stock.domain.exception.StockAlreadyExistsException;
import com.ecomm.stock.domain.model.Stock;
import com.ecomm.stock.adapter.out.persistence.entity.StockEntity;
import com.ecomm.stock.adapter.out.persistence.mapper.StockMovementLedgerPersistenceMapper;
import com.ecomm.stock.adapter.out.persistence.mapper.StockPersistenceMapper;
import com.ecomm.stock.adapter.out.persistence.repository.StockJpaRepository;
import com.ecomm.stock.adapter.out.persistence.repository.StockMovementLedgerJpaRepository;
import com.ecomm.stock.port.out.StockRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class StockPersistenceAdapter implements StockRepositoryPort {

    private static final String UNIQUE_SKU_CONSTRAINT = "uq_stocks_sku";

    private final StockJpaRepository stockJpaRepository;
    private final StockMovementLedgerJpaRepository ledgerJpaRepository;

    @Override
    @Transactional
    public Stock save(Stock stock) {
        StockEntity saved;
        try {
            saved = stockJpaRepository.saveAndFlush(StockPersistenceMapper.toEntity(stock));
        } catch (DataIntegrityViolationException e) {
            if (isUniqueSkuViolation(e)) {
                throw new StockAlreadyExistsException(stock.getSku(), e);
            }
            throw e;
        }
        ledgerJpaRepository.saveAll(stock.getPendingMovements().stream()
                .map(StockMovementLedgerPersistenceMapper::toEntity)
                .toList());
        return StockPersistenceMapper.toDomain(saved);
    }

    private static boolean isUniqueSkuViolation(DataIntegrityViolationException e) {
        if (e.getCause() instanceof ConstraintViolationException violation
                && UNIQUE_SKU_CONSTRAINT.equalsIgnoreCase(violation.getConstraintName())) {
            return true;
        }
        var message = e.getMostSpecificCause().getMessage();
        return message != null && message.toLowerCase().contains(UNIQUE_SKU_CONSTRAINT);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Stock> findById(UUID id) {
        return stockJpaRepository.findById(id).map(StockPersistenceMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Stock> findBySku(String sku) {
        return stockJpaRepository.findBySku(sku).map(StockPersistenceMapper::toDomain);
    }
}
