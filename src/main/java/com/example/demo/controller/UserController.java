package com.example.demo.controller;

import com.example.demo.model.Shop;
import com.example.demo.model.ShopProduct;
import com.example.demo.model.Order;
import com.example.demo.service.ShopService;
import com.example.demo.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final ShopService shopService;
    private final OrderService orderService;

    public UserController(ShopService shopService, OrderService orderService) {
        this.shopService = shopService;
        this.orderService = orderService;
    }

    @GetMapping("/shops")
    public List<Shop> listShops() {
        return shopService.getAllShops();
    }

    @GetMapping("/shops/{shopId}/products")
    public List<ShopProduct> getShopProducts(@PathVariable String shopId) {
        return shopService.getProductsInShop(shopId);
    }

    @GetMapping("/shops/{shopId}/products/{productId}")
    public ResponseEntity<ShopProduct> getProductDetails(@PathVariable String shopId,
                                                         @PathVariable String productId) {
        return shopService.getProductInShop(shopId, productId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/shops/{shopId}/products/{productId}/buy")
    public ResponseEntity<String> buyProduct(@PathVariable String shopId,
                                             @PathVariable String productId,
                                             @RequestParam int quantity) {
        // В реальном приложении нужно брать user из SecurityContext
        // Здесь просто пример
        Order order = new Order();
        order.setShopId(shopId);
        order.setProductId(productId);
        order.setQuantity(quantity);

        orderService.placeOrder(order);
        return ResponseEntity.ok("Product purchased successfully");
    }

    @GetMapping("/orders")
    public List<Order> viewOwnOrders(@RequestParam String userId) {
        return orderService.getOrdersByUser(userId);
    }
}
