package com.example.demo.controller;

import com.example.demo.model.Shop;
import com.example.demo.model.ShopProduct;
import com.example.demo.service.OrderService;
import com.example.demo.service.ShopService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserControllerTest {

    private ShopService shopService;
    private OrderService orderService;
    private UserController userController;

    @BeforeEach
    void setUp() {
        shopService = mock(ShopService.class);
        orderService = mock(OrderService.class);
        userController = new UserController(shopService, orderService);
    }

    @Test
    void testListShops() {
        Shop shop1 = new Shop();
        shop1.setId("1");
        shop1.setName("Shop1");

        Shop shop2 = new Shop();
        shop2.setId("2");
        shop2.setName("Shop2");

        when(shopService.getAllShops()).thenReturn(List.of(shop1, shop2));

        List<Shop> shops = userController.listShops();
        assertEquals(2, shops.size());
        assertEquals("Shop1", shops.get(0).getName());

        verify(shopService, times(1)).getAllShops();
    }

    @Test
    void testGetShopProducts() {
        ShopProduct sp = new ShopProduct();
        sp.setPrice(10);
        sp.setQuantity(5);

        when(shopService.getProductsInShop("1")).thenReturn(List.of(sp));

        List<ShopProduct> products = userController.getShopProducts("1");
        assertEquals(1, products.size());
        assertEquals(10, products.get(0).getPrice());

        verify(shopService, times(1)).getProductsInShop("1");
    }

    @Test
    void testGetProductDetailsFound() {
        ShopProduct sp = new ShopProduct();
        sp.setPrice(20);
        sp.setQuantity(2);

        when(shopService.getProductInShop("1", "p1")).thenReturn(Optional.of(sp));

        ResponseEntity<ShopProduct> response = userController.getProductDetails("1", "p1");
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertEquals(20, response.getBody().getPrice());
    }

    @Test
    void testGetProductDetailsNotFound() {
        when(shopService.getProductInShop("1", "p1")).thenReturn(Optional.empty());

        ResponseEntity<ShopProduct> response = userController.getProductDetails("1", "p1");
        assertEquals(404, response.getStatusCodeValue());
    }
}
