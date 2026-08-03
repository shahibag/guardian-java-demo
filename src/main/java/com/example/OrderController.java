package com.example;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping("/orders/{id}")
    public OrderResponse getOrder(@PathVariable String id) {
        OrderEntity entity = service.getOrder(id);
        return new OrderResponse(entity.getId(), entity.getStatus(), entity.getCustomerName());
    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderEntity>> listOrders() {
        return ResponseEntity.ok(service.findUnprocessedOrders());
    }
}
