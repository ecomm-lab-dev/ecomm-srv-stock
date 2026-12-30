package com.ecomm.stock.adapter.in.messaging.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateStockBase(
        @NotNull String productId,
        @NotBlank String sku) {
}
