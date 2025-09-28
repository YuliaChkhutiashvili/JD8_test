package com.example.demo.controller;

import com.example.demo.model.Shop;
import com.example.demo.model.Product;
import com.example.demo.model.User;
import com.example.demo.service.ShopService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final ShopService shopService;
    private final ProductService productService;
    private final UserService userService;

    public AdminController(ShopService shopService,
                           ProductService productService,
                           UserService userService) {
        this.shopService = shopService;
        this.productService = productService;
        this.userService = userService;
    }

    // Shops CRUD
    @PostMapping("/shops")
    public Shop addShop(@RequestBody Shop shop) {
        return shopService.addShop(shop);
    }

    @PutMapping("/shops/{shopId}")
    public Shop updateShop(@PathVariable String shopId, @RequestBody Shop shop) {
        shop.setId(shopId);
        return shopService.updateShop(shop);
    }

    @DeleteMapping("/shops/{shopId}")
    public ResponseEntity<Void> deleteShop(@PathVariable String shopId) {
        shopService.deleteShop(shopId);
        return ResponseEntity.ok().build();
    }

    // Add/remove product to shop
    @PostMapping("/shops/{shopId}/products")
    public void addProductToShop(@PathVariable String shopId, @RequestBody Product product,
                                 @RequestParam double price, @RequestParam int quantity) {
        shopService.addProductToShop(shopId, product, price, quantity);
    }

    @DeleteMapping("/shops/{shopId}/products/{productId}")
    public void removeProductFromShop(@PathVariable String shopId,
                                      @PathVariable String productId) {
        shopService.removeProductFromShop(shopId, productId);
    }

    // Manage users
    @GetMapping("/users")
    public List<User> listUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/users/{userId}/deactivate")
    public void deactivateUser(@PathVariable String userId) {
        userService.deactivateUser(userId);
    }
}
