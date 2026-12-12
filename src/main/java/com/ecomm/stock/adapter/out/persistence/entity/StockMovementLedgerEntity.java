package com.ecomm.stock.adapter.out.persistence.entity;

import com.ecomm.stock.domain.enums.MovementType;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;


@Builder
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity(name = "StockMovementLedger")
@Table(name = "stock_movement_ledger")
public class StockMovementLedgerEntity {

    @Id
    private UUID id;
    @Column(name = "product_id")
    private UUID productId;
    @Column(name = "reservation_id")
    private UUID reservationId;
    @Column(name = "quantity")
    private int quantity;
    @Column(name = "movement_type")
    @Enumerated(EnumType.STRING)
    private MovementType movementType;
    @Column(name = "movement_date")
    private OffsetDateTime movementDate;
}
