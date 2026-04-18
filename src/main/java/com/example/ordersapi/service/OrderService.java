package com.example.ordersapi.service;

import com.example.ordersapi.model.Order;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    private final List<Order> orders = new ArrayList<>();

    public OrderService() {
        orders.add(new Order("Demo Customer", new BigDecimal("79.99"), "CREATED"));
    }

    public List<Order> findAll() {
        return orders;
    }

    public Order create(Order order) {
        if (order.getStatus() == null || order.getStatus().isBlank()) {
            order.setStatus("CREATED");
        }
        orders.add(order);
        return order;
    }
}
