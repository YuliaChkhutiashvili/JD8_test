package com.example.demo.model;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ShopSalesSummary {
    private String shopId;
    private LocalDate date;
    private double totalSales;
}
