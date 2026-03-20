package com.siri.orderservice.service;

import com.siri.orderservice.dto.OrderRequest;
import com.siri.orderservice.entity.Order;
import com.siri.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repo;
    private final OrderPublisher publisher;
    private final UserClient userClient;

    public OrderService(OrderRepository repo,
                        OrderPublisher publisher,
                        UserClient userClient) {
        this.repo = repo;
        this.publisher = publisher;
        this.userClient = userClient;
    }

    public Order createOrder(OrderRequest request) {

        // Validate user
        Object user = userClient.getUser(request.getUserId());

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        Order order = new Order();
        order.setUserId(request.getUserId());
        order.setProduct(request.getProduct());
        order.setPrice(request.getPrice());
        order.setStatus("CREATED");
        order.setCreatedAt(LocalDateTime.now());

        Order saved = repo.save(order);

        // Publish event
        publisher.publishOrder(saved);

        return saved;
    }

    public Order getOrder(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public List<Order> getOrdersByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public Order updateStatus(Long id, String status) {
        Order order = getOrder(id);
        order.setStatus(status);
        return repo.save(order);
    }

    public void deleteOrder(Long id) {
        repo.deleteById(id);
    }
}
