package com.ecomm.stock.adapter.out.persistence.repository;

import com.ecomm.stock.adapter.out.persistence.entity.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ReservationJpaRepository extends JpaRepository<ReservationEntity, UUID> {

    List<ReservationEntity> findByOrderId(UUID orderId);
}
