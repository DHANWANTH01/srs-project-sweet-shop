package com.iamneo.ssims.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import com.iamneo.ssims.model.StockMovement;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardStats {
    private long totalProducts;
    private long lowStockAlerts;
    private long totalMovements;
    private double stockValuation;
    private List<StockMovement> recentMovements;
}
