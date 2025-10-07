package br.com.fiap.rabbitmqtest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.rabbitmqtest.model.OrderCreatedMessage;
import br.com.fiap.rabbitmqtest.service.OrderPublisher;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderPublisher orderPublisher;

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody OrderCreatedMessage message) {
        // Publica a mensagem no broker
        orderPublisher.publishOrderCreated(message);
        // Retorna resposta simples para o cliente
        return ResponseEntity.ok("Order message published: " + message.orderId());
    }
}
