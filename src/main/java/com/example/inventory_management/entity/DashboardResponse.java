package com.example.inventory_management.entity;

public class DashboardResponse {

    private long totalProducts;
    private long lowStockProducts;
    private long outOfStockProducts;

    public DashboardResponse(long totalProducts,
                             long lowStockProducts,
                             long outOfStockProducts) {
        this.totalProducts = totalProducts;
        this.lowStockProducts = lowStockProducts;
        this.outOfStockProducts = outOfStockProducts;
    }

    public long getTotalProducts() {
        return totalProducts;
    }

    public long getLowStockProducts() {
        return lowStockProducts;
    }

    public long getOutOfStockProducts() {
        return outOfStockProducts;
    }
}
