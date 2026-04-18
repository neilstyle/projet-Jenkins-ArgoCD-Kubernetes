package com.example.ordersapi.model;

import java.math.BigDecimal;
import java.util.UUID;

public class Order {
    private String id;
    private String customerName;
    private BigDecimal amount;
    private String status;

    public Order() {
        this.id = UUID.randomUUID().toString();
    }

    public Order(String customerName, BigDecimal amount, String status) {
        this.id = UUID.randomUUID().toString();
        this.customerName = customerName;
        this.amount = amount;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
