package com.example.demo.model;
import lombok.Data;
@Data
public class ShopProduct {
    private String productId;
    private double price;
    private int quantity; // available in that shop
}
