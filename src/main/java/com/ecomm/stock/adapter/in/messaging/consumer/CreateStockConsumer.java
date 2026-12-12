package com.ecomm.stock.adapter.in.messaging.consumer;

import com.ecomm.stock.adapter.config.RabbitMqConfig;
import com.ecomm.stock.adapter.in.messaging.dto.CreateStockBase;
import com.ecomm.stock.port.in.CreateStockUseCasePort;
import com.rabbitmq.client.Channel;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class CreateStockConsumer {

    private final CreateStockUseCasePort createStockUseCase;

    @RabbitListener(queues = RabbitMqConfig.STOCK_QUEUE)
    public void consume(@Payload CreateStockBase message,
                        Channel channel,
                        @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException
    {
        System.out.println("Received message from RabbitMQ: " + message);

        try
        {
            createStockUseCase.createStock(message);
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            System.err.println("Error processing message: " + e.getMessage());
            channel.basicNack(deliveryTag, false, true);
        }
    }
}
