package com.example.inventory_management.entity;

public class OutOfStockProductResponse {

    private String name;
    private Integer quantity;

    public OutOfStockProductResponse(String name, Integer quantity) {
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
