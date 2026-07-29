package com.example;

public class OrderResponse {

    private String id;
    private String status;
    private String customerName;

    public OrderResponse() {}

    public OrderResponse(String id, String status, String customerName) {
        this.id = id;
        this.status = status;
        this.customerName = customerName;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
}

    public String summary() {
        return id + ":" + status;
    }
