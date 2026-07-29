package com.example;

import java.util.List;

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

    public void retryUnprocessedOrders() {
        while (!findUnprocessedOrders().isEmpty()) {
            for (OrderEntity order : findUnprocessedOrders()) {
                order.setStatus("retrying");
                repository.save(order);
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

interface OrderRepository {
    List<OrderEntity> findByStatus(String status);
    java.util.Optional<OrderEntity> findById(String id);
    void save(OrderEntity order);
}
