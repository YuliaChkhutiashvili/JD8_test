package com.example.demo.service.impl;

import com.example.demo.model.Product;
import com.example.demo.model.Shop;
import com.example.demo.model.ShopProduct;
import com.example.demo.repository.ShopRepository;
import com.example.demo.service.ShopService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ShopServiceImpl implements ShopService {

    private final ShopRepository shopRepository;

    public ShopServiceImpl(ShopRepository shopRepository) {
        this.shopRepository = shopRepository;
    }

    @Override
    public Shop addShop(Shop shop) {
        return shopRepository.save(shop);
    }

    @Override
    public Optional<Shop> getShopById(String id) {
        return shopRepository.findById(id);
    }

    @Override
    public List<Shop> getAllShops() {
        return shopRepository.findAll();
    }

    @Override
    public void deleteShop(String id) {
        shopRepository.delete(id);
    }

    @Override
    public Shop updateShop(Shop shop) {
        return shopRepository.save(shop);
    }

    @Override
    public void addProductToShop(String shopId, Product product, double price, int quantity) {
        Shop shop = shopRepository.findById(shopId)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        if (shop.getProducts() == null) {
            shop.setProducts(new ArrayList<>());
        }

        ShopProduct shopProduct = new ShopProduct(product, price, quantity);
        shop.getProducts().add(shopProduct);

        shopRepository.save(shop);
    }

    @Override
    public void removeProductFromShop(String shopId, String productId) {
        Shop shop = shopRepository.findById(shopId)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        if (shop.getProducts() != null) {
            shop.getProducts().removeIf(sp -> sp.getProduct().getId().equals(productId));
        }

        shopRepository.save(shop);
    }

    @Override
    public void updateProductInShop(String shopId, String productId, double price, int quantity) {
        Shop shop = shopRepository.findById(shopId)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        if (shop.getProducts() != null) {
            for (ShopProduct sp : shop.getProducts()) {
                if (sp.getProduct().getId().equals(productId)) {
                    sp.setPrice(price);
                    sp.setQuantity(quantity);
                    break;
                }
            }
        }

        shopRepository.save(shop);
    }

    @Override
    public List<ShopProduct> getProductsInShop(String shopId) {
        Shop shop = shopRepository.findById(shopId)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        return shop.getProducts() != null ? shop.getProducts() : new ArrayList<>();
    }

    @Override
    public Optional<ShopProduct> getProductInShop(String shopId, String productId) {
        Shop shop = shopRepository.findById(shopId)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        if (shop.getProducts()
