package com.ecomm.stock.port.out;

import com.ecomm.stock.domain.model.StockMovementLedger;

import java.util.List;
import java.util.UUID;

/**
 * Consulta o histórico de movimentações. A gravação acontece apenas via {@link StockRepositoryPort#save}.
 */
public interface StockMovementLedgerRepositoryPort {

    List<StockMovementLedger> findByProductId(UUID productId);

    List<StockMovementLedger> findByReservationId(UUID reservationId);
}
