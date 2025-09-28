package com.example.demo.model;
import lombok.Data;
import java.util.*;
@Data
public class Shop {
    private final String id = UUID.randomUUID().toString();
    private String name;
    // map productId -> ShopProduct
    private Map<String, ShopProduct> products = new HashMap<>();
}
