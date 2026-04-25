package com.smartfood.order.repository;

import com.smartfood.order.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderRepository {

    private final Map<String, Order> orders = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(100);

    public Order save(Order order) {
        if (order.getOrderId() == null) {
            order.setOrderId(String.valueOf(counter.incrementAndGet()));
        }
        orders.put(order.getOrderId(), order);
        return order;
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }
}
