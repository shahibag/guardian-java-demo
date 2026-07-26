package com.example;

import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;

public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<OrderEntity> findUnprocessedOrders() {
        return repository.findByStatus("pending");
    }

    public OrderEntity getOrder(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }

    public void saveOrder(OrderEntity order) {
        repository.save(order);
    }

    @Scheduled(fixedDelay = 5000)
    public void retryUnprocessedOrders() {
        List<OrderEntity> unprocessed = findUnprocessedOrders();
        for (OrderEntity order : unprocessed) {
            order.setStatus("processed");
            repository.save(order);
        }
    }
}

interface OrderRepository {
    List<OrderEntity> findByStatus(String status);
    java.util.Optional<OrderEntity> findById(String id);
    void save(OrderEntity order);
}
