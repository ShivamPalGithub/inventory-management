package com.example.inventory_management.entity;

public class LowStockProductResponse {
    private String name;
    private Integer quantity;

    public LowStockProductResponse(String name, Integer quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public Integer getQuantity() {
        return quantity;
    }
}
