package com.siri.orderservice.controller;

import com.siri.orderservice.dto.OrderRequest;
import com.siri.orderservice.entity.Order;
import com.siri.orderservice.service.OrderService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order createOrder(@Valid @RequestBody OrderRequest request) {
        logger.info("📦 NEW ORDER HIT - Order request received: {}", request);
        logger.info("👤 User ID: {} | Product: {} | Price: ${}", 
                   request.getUserId(), request.getProduct(), request.getPrice());
        
        Order order = service.createOrder(request);
        
        logger.info("✅ ORDER CREATED - Order ID: {} | Status: {} | Created at: {}", 
                   order.getId(), order.getStatus(), order.getCreatedAt());
        
        return order;
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return service.getOrder(id);
    }

    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUser(@PathVariable Long userId) {
        return service.getOrdersByUser(userId);
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id,
                              @RequestParam String status) {
        return service.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {
        service.deleteOrder(id);
        return "Order deleted";
    }

}
