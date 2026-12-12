package com.ecomm.stock.adapter.out.persistence.impl;

import com.ecomm.stock.domain.model.Reservation;
import com.ecomm.stock.adapter.out.persistence.mapper.ReservationPersistenceMapper;
import com.ecomm.stock.adapter.out.persistence.repository.ReservationJpaRepository;
import com.ecomm.stock.port.out.ReservationRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ReservationPersistenceAdapter implements ReservationRepositoryPort {

    private final ReservationJpaRepository reservationJpaRepository;

    @Override
    @Transactional
    public Reservation save(Reservation reservation) {
        var saved = reservationJpaRepository.save(ReservationPersistenceMapper.toEntity(reservation));
        return ReservationPersistenceMapper.toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Reservation> findById(UUID id) {
        return reservationJpaRepository.findById(id).map(ReservationPersistenceMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> findByOrderId(UUID orderId) {
        return reservationJpaRepository.findByOrderId(orderId).stream()
                .map(ReservationPersistenceMapper::toDomain)
                .toList();
    }
}
