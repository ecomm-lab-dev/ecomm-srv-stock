package com.ecomm.stock.domain.model;

import com.ecomm.stock.domain.enums.MovementType;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Builder(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Stock {

    private UUID id;
    private UUID productId;
    private String sku;
    private int quantity;
    private int reservedQuantity;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    private final List<StockMovementLedger> pendingMovements = new ArrayList<>();

    public static Stock of(String productId, String sku) {
        if (productId == null || sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("Product ID and SKU are required");
        }
        return Stock.builder()
                .id(UUID.randomUUID())
                .productId(UUID.fromString(productId))
                .sku(sku)
                .quantity(0)
                .reservedQuantity(0)
                .createdAt(OffsetDateTime.now())
                .updatedAt(OffsetDateTime.now())
                .build();
    }

    public static Stock restore(UUID id, UUID productId, String sku, int quantity, int reservedQuantity,
                                OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        return Stock.builder()
                .id(id)
                .productId(productId)
                .sku(sku)
                .quantity(quantity)
                .reservedQuantity(reservedQuantity)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build();
    }

    public void increase(int quantity, UUID reservationId) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero"); // trocar essa exception por uma de dominio
        }
        this.quantity += quantity;
        this.pendingMovements.add(StockMovementLedger.of(this.productId, reservationId, quantity, MovementType.INCREASE));
    }

    public List<StockMovementLedger> getPendingMovements() {
        return List.copyOf(this.pendingMovements);
    }
}
