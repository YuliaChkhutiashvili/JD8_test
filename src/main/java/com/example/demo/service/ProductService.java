package com.example.demo.service;

import com.example.demo.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    Product addProduct(Product product);
    Optional<Product> getProductById(String id);
    List<Product> getAllProducts();
    void deleteProduct(String id);
}
