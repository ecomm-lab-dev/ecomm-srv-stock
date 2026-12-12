package com.ecomm.stock.port.in;

import com.ecomm.stock.adapter.in.messaging.dto.CreateStockBase;

public interface CreateStockUseCasePort {

    void createStock(CreateStockBase input);
}
