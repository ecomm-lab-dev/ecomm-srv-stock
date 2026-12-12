package com.ecomm.stock.domain.model;

import com.ecomm.stock.domain.enums.MovementType;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Builder(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class StockMovementLedger {

    private UUID id;
    private UUID productId;
    private UUID reservationId;
    private int quantity;
    private MovementType movementType;
    private OffsetDateTime movementDate;

    public static StockMovementLedger of(UUID productId, UUID reservationId, int quantity, MovementType movementType) {
        return StockMovementLedger.builder()
                .id(UUID.randomUUID())
                .productId(productId)
                .reservationId(reservationId)
                .quantity(quantity)
                .movementType(movementType)
                .movementDate(OffsetDateTime.now())
                .build();
    }

    public static StockMovementLedger restore(UUID id, UUID productId, UUID reservationId, int quantity,
                                              MovementType movementType, OffsetDateTime movementDate) {
        return StockMovementLedger.builder()
                .id(id)
                .productId(productId)
                .reservationId(reservationId)
                .quantity(quantity)
                .movementType(movementType)
                .movementDate(movementDate)
                .build();
    }
}
