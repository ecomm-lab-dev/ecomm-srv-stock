package com.ecomm.stock.domain.model;

import com.ecomm.stock.domain.enums.ReservationStatus;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Builder(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Reservation {

    private UUID id;
    private UUID orderId;
    private UUID productId;
    private String clientId;
    private Integer reservedQuantity;
    private ReservationStatus status;
    private OffsetDateTime reservationDate;
    private OffsetDateTime expirationDate;

    public static Reservation of(UUID productId, String clientId, Integer reservedQuantity, OffsetDateTime reservationDate, OffsetDateTime expirationDate) {
        return Reservation.builder()
                .id(UUID.randomUUID())
                .orderId(UUID.randomUUID())
                .productId(productId)
                .clientId(clientId)
                .reservedQuantity(reservedQuantity)
                .status(ReservationStatus.PENDING)
                .reservationDate(reservationDate)
                .expirationDate(expirationDate)
                .build();
    }

    public static Reservation restore(UUID id, UUID orderId, UUID productId, String clientId, Integer reservedQuantity,
                                      ReservationStatus status, OffsetDateTime reservationDate,
                                      OffsetDateTime expirationDate) {
        return Reservation.builder()
                .id(id)
                .orderId(orderId)
                .productId(productId)
                .clientId(clientId)
                .reservedQuantity(reservedQuantity)
                .status(status)
                .reservationDate(reservationDate)
                .expirationDate(expirationDate)
                .build();
    }
}
