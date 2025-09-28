package com.example.demo.scheduler;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.AnalyticsRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ShopSalesAggregator {
    private final OrderRepository orderRepository;
    private final AnalyticsRepository analyticsRepository;

    // Выполнять каждый день в 23:59 (cron) — пример
    @Scheduled(cron = "0 59 23 * * ?")
    public void aggregateDailySales() {
        var orders = orderRepository.findAll();
        var map = new HashMap<String, Double>(); // shopId -> total
        for (var o : orders) {
            map.merge(o.getShopId(), o.getTotal(), Double::sum);
        }
        map.forEach((shopId, total) -> analyticsRepository.save(shopId, total));
    }
}
