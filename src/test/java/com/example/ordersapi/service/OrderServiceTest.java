package com.example.ordersapi.service;

import com.example.ordersapi.model.Order;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    @Test
    void shouldCreateOrderWithDefaultStatusWhenMissing() {
        OrderService service = new OrderService();
        Order order = new Order();
        order.setCustomerName("Yves");
        order.setAmount(new BigDecimal("99.90"));

        Order saved = service.create(order);

        assertNotNull(saved.getId());
        assertEquals("CREATED", saved.getStatus());
        assertTrue(service.findAll().size() >= 2);
    }
}
