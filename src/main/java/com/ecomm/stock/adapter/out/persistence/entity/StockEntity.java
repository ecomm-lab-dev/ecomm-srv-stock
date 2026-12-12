package com.ecomm.stock.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Builder
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity(name = "Stock")
@Table(name = "stocks")
public class StockEntity {

    @Id
    private UUID id;
    @Column(name = "product_id")
    private UUID productId;
    @Column(name = "sku", unique = true)
    private String sku;
    @Column(name = "quantity")
    private int quantity;
    @Column(name = "reserved_quantity")
    private int reservedQuantity;
    @Column(name = "created_at")
    private OffsetDateTime createdAt;
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}
