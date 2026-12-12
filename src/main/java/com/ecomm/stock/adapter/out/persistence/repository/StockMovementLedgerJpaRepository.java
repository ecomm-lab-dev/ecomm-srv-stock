package com.ecomm.stock.adapter.out.persistence.repository;

import com.ecomm.stock.adapter.out.persistence.entity.StockMovementLedgerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface StockMovementLedgerJpaRepository extends JpaRepository<StockMovementLedgerEntity, UUID> {

    List<StockMovementLedgerEntity> findByProductIdOrderByMovementDateAsc(UUID productId);

    List<StockMovementLedgerEntity> findByReservationIdOrderByMovementDateAsc(UUID reservationId);
}
