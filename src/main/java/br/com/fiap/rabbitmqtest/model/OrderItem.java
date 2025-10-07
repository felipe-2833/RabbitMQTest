package br.com.fiap.rabbitmqtest.model;

public record OrderItem(
        String productId,
        int quantity
) {}
