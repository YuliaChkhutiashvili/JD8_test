package com.example.demo.service.impl;

import com.example.demo.model.ShopSalesSummary;
import com.example.demo.repository.AnalyticsRepository;
import com.example.demo.service.AnalyticsService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    private final AnalyticsRepository analyticsRepository;

    public AnalyticsServiceImpl(AnalyticsRepository analyticsRepository) {
        this.analyticsRepository = analyticsRepository;
    }

    @Override
    public void saveSummary(ShopSalesSummary summary) {
        analyticsRepository.save(summary);
    }

    @Override
    public List<ShopSalesSummary> getSummariesByShop(String shopId) {
        return analyticsRepository.findByShopId(shopId);
    }

    @Override
    public List<ShopSalesSummary> getSummariesByDate(LocalDate date) {
        return analyticsRepository.findByDate(date);
    }

    @Override
    public List<ShopSalesSummary> getAllSummaries() {
        return analyticsRepository.findAll();
    }
}
