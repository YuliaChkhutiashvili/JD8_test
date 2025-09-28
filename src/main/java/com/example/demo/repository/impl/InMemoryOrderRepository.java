package com.example.demo.repository.impl;

import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepository;

import java.util.*;

public class InMemoryOrderRepository implements OrderRepository {

    private final Map<String, Order> orders = new HashMap<>();

    @Override
    public Order save(Order order) {
        orders.put(order.getId(), order);
        return order;
    }

    @Override
    public Optional<Order> findById(String id) {
        return Optional.ofNullable(orders.get(id));
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    @Override
    public List<Order> findByUserId(String userId) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders.values()) {
            if (o.getUserId().equals(userId)) {
                result.add(o);
            }
        }
        return result;
    }

    @Override
    public List<Order> findByShopId(String shopId) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders.values()) {
            if (o.getShopId().equals(shopId)) {
                result.add(o);
            }
        }
        return result;
    }
}
