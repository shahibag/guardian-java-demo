package com.example;

public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    public OrderEntity getOrder(String id) {
        return service.getOrder(id);
    }
}
