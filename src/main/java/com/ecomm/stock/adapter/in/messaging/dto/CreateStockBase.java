package com.ecomm.stock.adapter.in.messaging.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateStockBase(
        @NotNull UUID productId,
        @NotBlank String sku) {
}
