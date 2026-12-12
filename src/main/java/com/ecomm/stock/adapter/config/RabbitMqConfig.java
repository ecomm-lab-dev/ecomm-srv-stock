package com.ecomm.stock.adapter.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    public static final String STOCK_QUEUE = "create-stock";
    public static final String STOCK_DLX = "stock.dlx";
    public static final String STOCK_DLQ = "create-stock.dlq";
    public static final String STOCK_DLQ_ROUTING_KEY = "create-stock.dlq";

    @Bean
    public DirectExchange stockDlx() {
        return new DirectExchange(STOCK_DLX, true, false);
    }

    @Bean
    public Queue stockDlq() {
        return QueueBuilder.durable(STOCK_DLQ).quorum().build();
    }

    @Bean
    public Binding stockDlqBinding(Queue stockDlq, DirectExchange stockDlx) {
        return BindingBuilder.bind(stockDlq).to(stockDlx).with(STOCK_DLQ_ROUTING_KEY);
    }

    @Bean
    public Queue stockQueue() {
        return QueueBuilder
                .durable(STOCK_QUEUE)
                .quorum()
                .withArgument("x-delivery-limit", 5) // define o número de tentativas de processamento antes de enviar para a DLQ
                .deadLetterExchange(STOCK_DLX)
                .deadLetterRoutingKey(STOCK_DLQ_ROUTING_KEY)
                .build();
    }

    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
