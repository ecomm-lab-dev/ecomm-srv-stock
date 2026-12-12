package com.ecomm.stock.application;

import com.ecomm.stock.application.usecase.CreateStockUseCase;
import com.ecomm.stock.domain.model.Stock;
import com.ecomm.stock.adapter.in.messaging.dto.CreateStockBase;
import com.ecomm.stock.port.out.StockRepositoryPort;
import com.ecomm.stock.domain.exception.StockAlreadyExistsException;
import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CreateStockUseCaseTest {

    private final InMemoryStockRepository repository = new InMemoryStockRepository();
    private final CreateStockUseCase useCase = new CreateStockUseCase(
            Validation.buildDefaultValidatorFactory().getValidator(), repository);

    @Test
    void createsAndSavesEmptyStockForTheProduct() {
        var input = new CreateStockBase(UUID.randomUUID(), "SKU-01");
        useCase.createStock(input);

        var stock = repository.findBySku("SKU-01").orElseThrow();
        assertNotNull(stock.getId());
        assertEquals(input.productId(), stock.getProductId());
        assertEquals(input.sku(), stock.getSku());
        assertEquals(0, stock.getQuantity());
        assertEquals(0, stock.getReservedQuantity());
    }

    @Test
    void rejectsMissingProductOrBlankSku() {
        assertThrows(RuntimeException.class,
                () -> useCase.createStock(new CreateStockBase(null, "SKU-01")));
        assertThrows(RuntimeException.class,
                () -> useCase.createStock(new CreateStockBase(UUID.randomUUID(), " ")));
        assertTrue(repository.stocks.isEmpty());
    }

    @Test
    void failsWhenStockAlreadyExists() {
        var failingRepository = new StockRepositoryPort() {
            @Override
            public Stock save(Stock stock) {
                throw new StockAlreadyExistsException(stock.getSku(), null);
            }

            @Override
            public Optional<Stock> findById(UUID id) {
                return Optional.empty();
            }

            @Override
            public Optional<Stock> findBySku(String sku) {
                return Optional.empty();
            }
        };
        var useCaseWithDuplicate = new CreateStockUseCase(
                Validation.buildDefaultValidatorFactory().getValidator(), failingRepository);

        var ex = assertThrows(RuntimeException.class,
                () -> useCaseWithDuplicate.createStock(new CreateStockBase(UUID.randomUUID(), "SKU-01")));
        assertTrue(ex.getMessage().contains("already exists"));
    }

    private static final class InMemoryStockRepository implements StockRepositoryPort {

        private final Map<UUID, Stock> stocks = new HashMap<>();

        @Override
        public Stock save(Stock stock) {
            stocks.put(stock.getId(), stock);
            return stock;
        }

        @Override
        public Optional<Stock> findById(UUID id) {
            return Optional.ofNullable(stocks.get(id));
        }

        @Override
        public Optional<Stock> findBySku(String sku) {
            return stocks.values().stream().filter(stock -> stock.getSku().equals(sku)).findFirst();
        }
    }
}
