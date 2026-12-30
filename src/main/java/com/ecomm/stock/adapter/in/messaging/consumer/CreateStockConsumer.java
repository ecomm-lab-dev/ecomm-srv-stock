package com.ecomm.stock.adapter.in.messaging.consumer;

import com.ecomm.stock.adapter.config.RabbitMqConfig;
import com.ecomm.stock.adapter.in.messaging.dto.CreateStockBase;
import com.ecomm.stock.port.in.CreateStockUseCasePort;
import com.rabbitmq.client.Channel;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class CreateStockConsumer {

    private final JsonMapper jsonMapper;
    private final CreateStockUseCasePort createStockUseCase;

    @RabbitListener(queues = RabbitMqConfig.STOCK_QUEUE)
    public void consume(Message amqpMessage,
                        Channel channel,
                        @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException
    {
        String message = new String(amqpMessage.getBody(), StandardCharsets.UTF_8);
        System.out.println("Received message from RabbitMQ: " + message);

        try
        {
            CreateStockBase createStockBase = jsonMapper.readValue(message, CreateStockBase.class);
            createStockUseCase.createStock(createStockBase);
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            System.err.println("Error processing message: " + e.getMessage());
            channel.basicNack(deliveryTag, false, true);
        }
    }
}
