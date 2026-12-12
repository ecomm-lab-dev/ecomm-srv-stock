package com.ecomm.stock.port.out;

import com.ecomm.stock.domain.exception.StockAlreadyExistsException;
import com.ecomm.stock.domain.model.Stock;

import java.util.Optional;
import java.util.UUID;

public interface StockRepositoryPort {

    /**
     * Persiste o estoque.
     *
     * @throws StockAlreadyExistsException se já houver estoque cadastrado com o mesmo SKU
     */
    Stock save(Stock stock);

    Optional<Stock> findById(UUID id);

    Optional<Stock> findBySku(String sku);
}
