package com.ecomm.stock.port.out;

import com.ecomm.stock.domain.model.Reservation;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReservationRepositoryPort {

    Reservation save(Reservation reservation);

    Optional<Reservation> findById(UUID id);

    List<Reservation> findByOrderId(UUID orderId);
}
