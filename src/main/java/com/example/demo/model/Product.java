package com.example.demo.model;
import lombok.Data;
import java.util.UUID;

@Data
public class Product {
    private final String id = UUID.randomUUID().toString();
    private String name;
    private String description;
}
