package com.example;

public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    public OrderResponse getOrder(String id) {
        OrderEntity entity = service.getOrder(id);
        return new OrderResponse(entity.getId(), entity.getStatus(), entity.getCustomerName());
    }
}
