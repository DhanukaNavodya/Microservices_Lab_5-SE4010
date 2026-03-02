package com.order.Order.Service.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "orders")
public class Order {

    @Id
    private String id;

    private String item;
    private int quantity;
    private String customerId;

    private String status;      // e.g., PENDING, CONFIRMED
    private Instant createdAt;  // audit field

    public Order() {}

    public Order(String item, int quantity, String customerId, String status, Instant createdAt) {
        this.item = item;
        this.quantity = quantity;
        this.customerId = customerId;
        this.status = status;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public String getItem() { return item; }
    public int getQuantity() { return quantity; }
    public String getCustomerId() { return customerId; }
    public String getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }

    public void setId(String id) { this.id = id; }
    public void setItem(String item) { this.item = item; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public void setStatus(String status) { this.status = status; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}