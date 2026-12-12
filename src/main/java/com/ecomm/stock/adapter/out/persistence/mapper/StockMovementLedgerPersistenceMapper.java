package com.ecomm.stock.adapter.out.persistence.mapper;

import com.ecomm.stock.domain.model.StockMovementLedger;
import com.ecomm.stock.adapter.out.persistence.entity.StockMovementLedgerEntity;

public final class StockMovementLedgerPersistenceMapper {

    private StockMovementLedgerPersistenceMapper() {
    }

    public static StockMovementLedgerEntity toEntity(StockMovementLedger movement) {
        return StockMovementLedgerEntity.builder()
                .id(movement.getId())
                .productId(movement.getProductId())
                .reservationId(movement.getReservationId())
                .quantity(movement.getQuantity())
                .movementType(movement.getMovementType())
                .movementDate(movement.getMovementDate())
                .build();
    }

    public static StockMovementLedger toDomain(StockMovementLedgerEntity entity) {
        return StockMovementLedger.restore(
                entity.getId(),
                entity.getProductId(),
                entity.getReservationId(),
                entity.getQuantity(),
                entity.getMovementType(),
                entity.getMovementDate());
    }
}
