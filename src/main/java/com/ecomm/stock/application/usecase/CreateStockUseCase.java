package com.ecomm.stock.application.usecase;

import com.ecomm.stock.domain.exception.StockAlreadyExistsException;
import com.ecomm.stock.domain.model.Stock;
import com.ecomm.stock.adapter.in.messaging.dto.CreateStockBase;
import com.ecomm.stock.port.in.CreateStockUseCasePort;
import com.ecomm.stock.port.out.StockRepositoryPort;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CreateStockUseCase implements CreateStockUseCasePort {

    private final Validator validator;
    private final StockRepositoryPort stockRepository;

    @Override
    public void createStock(CreateStockBase input) {

        try {
            validate(input);
            stockRepository.save(Stock.of(input.productId(), input.sku()));
        } catch (StockAlreadyExistsException e) {
            throw new RuntimeException("Stock already exists for productId: " + input.productId() + " and sku: " + input.sku());
        }
    }

    public void validate(CreateStockBase command) {
        var message = validator.validate(command).stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .sorted()
                .collect(Collectors.joining("; "));

        if (!message.isEmpty()) {
            //log.warn("Product creation rejected: validation failed. violations={}", message);
            throw new RuntimeException(message);
        }
    }
}
