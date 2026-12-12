package com.ecomm.stock.adapter.out.persistence.repository;

import com.ecomm.stock.adapter.out.persistence.entity.StockEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface StockJpaRepository extends JpaRepository<StockEntity, UUID> {

    Optional<StockEntity> findBySku(String sku);
}
