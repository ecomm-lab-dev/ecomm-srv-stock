package com.ecomm.stock.adapter.out.persistence.entity;

import com.ecomm.stock.domain.enums.ReservationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Builder
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity(name = "Reservation")
@Table(name = "reservations")
public class ReservationEntity {

    @Id
    private UUID id;
    @Column(name = "order_id")
    private UUID orderId;
    @Column(name = "product_id")
    private UUID productId;
    @Column(name = "client_id")
    private String clientId;
    @Column(name = "reserved_quantity")
    private Integer reservedQuantity;
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private ReservationStatus status;
    @Column(name = "reservation_date")
    private OffsetDateTime reservationDate;
    @Column(name = "expiration_date")
    private OffsetDateTime expirationDate;
}
