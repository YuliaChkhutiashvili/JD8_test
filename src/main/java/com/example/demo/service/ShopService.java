package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.model.Shop;
import com.example.demo.model.ShopProduct;

import java.util.List;
import java.util.Optional;

public interface ShopService {

    Shop addShop(Shop shop);

    Optional<Shop> getShopById(String id);

    List<Shop> getAllShops();

    void deleteShop(String id);

    Shop updateShop(Shop shop);

    // Работа с продуктами внутри магазина
    void addProductToShop(String shopId, Product product, double price, int quantity);

    void removeProductFromShop(String shopId, String productId);

    void updateProductInShop(String shopId, String productId, double price, int quantity);

    List<ShopProduct> getProductsInShop(String
