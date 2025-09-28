package com.example.demo.repository.impl;
import com.example.demo.repository.ShopRepository;
import com.example.demo.model.Shop;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class InMemoryShopRepository implements ShopRepository {
    private final Map<String, Shop> map = new LinkedHashMap<>();
    @Override public Shop save(Shop shop){ map.put(shop.getId(), shop); return shop;}
    @Override public Optional<Shop> findById(String id){ return Optional.ofNullable(map.get(id));}
    @Override public List<Shop> findAll(){ return new ArrayList<>(map.values());}
    @Override public void delete(String id){ map.remove(id); }
}
