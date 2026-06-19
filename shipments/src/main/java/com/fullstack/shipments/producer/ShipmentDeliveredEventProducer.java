package com.fullstack.shipments.producer;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
public class ShipmentDeliveredEventProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${smartlogix.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${smartlogix.rabbitmq.shipment-delivered.routing-key}")
    private String shipmentDeliveredRoutingKey;

    public ShipmentDeliveredEventProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(UUID orderId, UUID shipmentId) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("orderId", orderId.toString());
            payload.put("shipmentId", shipmentId.toString());
            payload.put("status", "DELIVERED");

            rabbitTemplate.convertAndSend(exchangeName, shipmentDeliveredRoutingKey, payload);
        } catch (AmqpException exception) {
            System.out.println("SHIPMENTS RABBITMQ: No se pudo publicar pedido entregado: " + exception.getMessage());
        }
    }
}
