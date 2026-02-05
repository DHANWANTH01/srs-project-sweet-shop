package com.iamneo.ssims.service;

import com.iamneo.ssims.dto.DashboardStats;
import com.iamneo.ssims.repository.ProductRepository;
import com.iamneo.ssims.repository.StockMovementRepository;
import com.iamneo.ssims.repository.StockEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private StockMovementRepository stockMovementRepository;

    @Autowired
    private StockEntryRepository stockEntryRepository;

    public DashboardStats getStats() {
        long totalProducts = productRepository.count();
        long totalMovements = stockMovementRepository.count();
        
        // Simple low stock alert: products with total quantity across all entries < 10
        // This is a bit naive but works for a basic dashboard
        long lowStockAlerts = stockEntryRepository.findAll().stream()
                .collect(Collectors.groupingBy(entry -> entry.getProduct().getProductId(),
                        Collectors.summingInt(entry -> entry.getQuantity())))
                .values().stream()
                .filter(totalQty -> totalQty < 10)
                .count();

        // Since we don't have price, let's just sum all quantities as a valuation placeholder
        // or just return 0 for now.
        double stockValuation = stockEntryRepository.findAll().stream()
                .mapToDouble(entry -> entry.getQuantity())
                .sum();

        // Get recent movements (last 5)
        var recentMovements = stockMovementRepository.findAll().stream()
                .sorted((a, b) -> b.getMovementId().compareTo(a.getMovementId()))
                .limit(5)
                .collect(Collectors.toList());

        return new DashboardStats(totalProducts, lowStockAlerts, totalMovements, stockValuation, recentMovements);
    }
}
