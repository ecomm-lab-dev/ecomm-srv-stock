package com.ecomm.stock.domain.model;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class StockTest {

    @Test
    void createsStockWithZeroQuantities() {
        var productId = UUID.randomUUID();

        var stock = Stock.of(productId, "SKU-01");

        assertNotNull(stock.getId());
        assertEquals(productId, stock.getProductId());
        assertEquals("SKU-01", stock.getSku());
        assertEquals(0, stock.getQuantity());
        assertEquals(0, stock.getReservedQuantity());
    }

    @Test
    void rejectsNullProductOrBlankSku() {
        assertThrows(IllegalArgumentException.class, () -> Stock.of(null, "SKU-01"));
        assertThrows(IllegalArgumentException.class, () -> Stock.of(UUID.randomUUID(), " "));
    }

    @Test
    void increaseAddsQuantityAndRegistersMovement() {
        var stock = Stock.of(UUID.randomUUID(), "SKU-01");

        stock.increase(5, UUID.randomUUID());

        assertEquals(5, stock.getQuantity());
        assertEquals(1, stock.getPendingMovements().size());
    }

    @Test
    void increaseRejectsNonPositiveQuantity() {
        var stock = Stock.of(UUID.randomUUID(), "SKU-01");

        assertThrows(IllegalArgumentException.class, () -> stock.increase(0, UUID.randomUUID()));
        assertEquals(0, stock.getQuantity());
    }
}
