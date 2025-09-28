package com.example.demo.service;

import com.example.demo.model.ShopSalesSummary;

import java.time.LocalDate;
import java.util.List;

public interface AnalyticsService {
    void saveSummary(ShopSalesSummary summary);
    List<ShopSalesSummary> getSummariesByShop(String shopId);
    List<ShopSalesSummary> getSummariesByDate(LocalDate date);
    List<ShopSalesSummary> getAllSummaries();
}
