package com.example.demo.repository.impl;

import com.example.demo.model.ShopSalesSummary;
import com.example.demo.repository.AnalyticsRepository;

import java.time.LocalDate;
import java.util.*;

public class InMemoryAnalyticsRepository implements AnalyticsRepository {

    private final List<ShopSalesSummary> summaries = new ArrayList<>();

    @Override
    public void save(ShopSalesSummary summary) {
        summaries.add(summary);
    }

    @Override
    public List<ShopSalesSummary> findByShopId(String shopId) {
        List<ShopSalesSummary> result = new ArrayList<>();
        for (ShopSalesSummary s : summaries) {
            if (s.getShopId().equals(shopId)) {
                result.add(s);
            }
        }
        return result;
    }

    @Override
    public List<ShopSalesSummary> findByDate(LocalDate date) {
        List<ShopSalesSummary> result = new ArrayList<>();
        for (ShopSalesSummary s : summaries) {
            if (s.getDate().equals(date)) {
                result.add(s);
            }
        }
        return result;
    }

    @Override
    public List<ShopSalesSummary> findAll() {
        return new ArrayList<>(summaries);
    }
}
