package com.ecomm.stock.domain.exception;

public class StockAlreadyExistsException extends RuntimeException {

    public StockAlreadyExistsException(String sku, Throwable cause) {
        super("Stock already exists for SKU " + sku, cause);
    }
}
