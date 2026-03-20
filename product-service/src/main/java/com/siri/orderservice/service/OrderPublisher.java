package com.siri.orderservice.service;

import com.siri.orderservice.entity.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderPublisher {
    private static final Logger logger = LoggerFactory.getLogger(OrderPublisher.class);
    private final RabbitTemplate rabbitTemplate;

    public OrderPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishOrder(Order order) {
        logger.info("🚀 PUBLISHING ORDER EVENT - Order ID: {} | Status: {}", order.getId(), order.getStatus());
        logger.info("📤 Queue: order.queue | Payload: {}", order);
        
        rabbitTemplate.convertAndSend("order.queue", order);
        
        logger.info("✅ ORDER PUBLISHED SUCCESSFULLY - Order ID: {} sent to message queue", order.getId());
    }
}
