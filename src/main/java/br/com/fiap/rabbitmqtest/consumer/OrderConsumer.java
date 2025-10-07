package br.com.fiap.rabbitmqtest.consumer;

import br.com.fiap.rabbitmqtest.config.RabbitConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import br.com.fiap.rabbitmqtest.model.OrderCreatedMessage;

@Slf4j
@Component
public class OrderConsumer {

    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void processOrderCreated(OrderCreatedMessage message) {
        log.info("Received OrderCreatedMessage: " + message);
        // aqui você pode simular lógica de estoque ou notificação
    }
}
