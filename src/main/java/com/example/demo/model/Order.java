package com.example.demo.model;
import lombok.Data;
import java.time.Instant;
import java.util.*;
@Data
public class Order {
    private final String id = UUID.randomUUID().toString();
    private Instant created = Instant.now();
    private String userId;
    private String shopId;
    private List<OrderItem> items = new ArrayList<>();
    private double total;
}