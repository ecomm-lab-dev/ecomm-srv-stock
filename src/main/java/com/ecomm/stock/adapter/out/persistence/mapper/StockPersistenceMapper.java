package com.ecomm.stock.adapter.out.persistence.mapper;

import com.ecomm.stock.domain.model.Stock;
import com.ecomm.stock.adapter.out.persistence.entity.StockEntity;

public final class StockPersistenceMapper {

    private StockPersistenceMapper() {
    }

    public static StockEntity toEntity(Stock stock) {
        return StockEntity.builder()
                .id(stock.getId())
                .productId(stock.getProductId())
                .sku(stock.getSku())
                .quantity(stock.getQuantity())
                .reservedQuantity(stock.getReservedQuantity())
                .createdAt(stock.getCreatedAt())
                .updatedAt(stock.getUpdatedAt())
                .build();
    }

    public static Stock toDomain(StockEntity entity) {
        return Stock.restore(
                entity.getId(),
                entity.getProductId(),
                entity.getSku(),
                entity.getQuantity(),
                entity.getReservedQuantity(),
                entity.getCreatedAt(),
                entity.getUpdatedAt());
    }
}
