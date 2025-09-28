package com.example.demo.service;

import com.example.demo.model.Order;

import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order placeOrder(Order order);
    Optional<Order> findById(String id);
    List<Order> getAllOrders();
    List<Order> getOrdersByUser(String userId);
    List<Order> getOrdersByShop(String shopId);
}
