package com.ecomm.stock.adapter.out.persistence.mapper;

import com.ecomm.stock.domain.model.Reservation;
import com.ecomm.stock.adapter.out.persistence.entity.ReservationEntity;

public final class ReservationPersistenceMapper {

    private ReservationPersistenceMapper() {
    }

    public static ReservationEntity toEntity(Reservation reservation) {
        return ReservationEntity.builder()
                .id(reservation.getId())
                .orderId(reservation.getOrderId())
                .productId(reservation.getProductId())
                .clientId(reservation.getClientId())
                .reservedQuantity(reservation.getReservedQuantity())
                .status(reservation.getStatus())
                .reservationDate(reservation.getReservationDate())
                .expirationDate(reservation.getExpirationDate())
                .build();
    }

    public static Reservation toDomain(ReservationEntity entity) {
        return Reservation.restore(
                entity.getId(),
                entity.getOrderId(),
                entity.getProductId(),
                entity.getClientId(),
                entity.getReservedQuantity(),
                entity.getStatus(),
                entity.getReservationDate(),
                entity.getExpirationDate());
    }
}
