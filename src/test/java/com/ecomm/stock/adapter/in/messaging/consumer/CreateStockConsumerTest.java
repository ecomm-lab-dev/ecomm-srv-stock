package com.ecomm.stock.adapter.in.messaging.consumer;

import com.ecomm.stock.adapter.in.messaging.dto.CreateStockBase;
import com.ecomm.stock.port.in.CreateStockUseCasePort;
import com.rabbitmq.client.Channel;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CreateStockConsumerTest {

    private final CreateStockUseCasePort useCase = mock(CreateStockUseCasePort.class);
    private final Channel channel = mock(Channel.class);
    private final CreateStockConsumer consumer = new CreateStockConsumer(useCase);

    private final CreateStockBase message = new CreateStockBase(UUID.randomUUID(), "SKU-01");

    @Test
    void acksMessageWhenUseCaseSucceeds() throws IOException {
        consumer.consume(message, channel, 1L);

        verify(useCase).createStock(message);
        verify(channel).basicAck(1L, false);
        verify(channel, never()).basicNack(anyLong(), anyBoolean(), anyBoolean());
    }

    @Test
    void nacksWithRequeueWhenUseCaseFails() throws IOException {
        doThrow(new RuntimeException("boom")).when(useCase).createStock(any());

        consumer.consume(message, channel, 2L);

        verify(channel).basicNack(2L, false, true);
        verify(channel, never()).basicAck(anyLong(), anyBoolean());
    }
}
