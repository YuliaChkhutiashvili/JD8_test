package com.example.demo.repository;
import com.example.demo.model.*;
import java.util.*;

public interface ShopRepository {
    Shop save(Shop shop);
    Optional<Shop> findById(String id);
    List<Shop> findAll();
    void delete(String id);
}
