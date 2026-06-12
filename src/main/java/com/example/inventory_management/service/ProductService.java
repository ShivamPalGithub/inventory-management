package com.example.inventory_management.service;

import com.example.inventory_management.entity.LowStockProductResponse;
import com.example.inventory_management.entity.OutOfStockProductResponse;
import com.example.inventory_management.entity.Product;
import com.example.inventory_management.entity.DashboardResponse;

import java.util.List;

public interface ProductService {
    Product saveProduct(Product product);

    List<Product> getAllProducts();

    Product updateProduct(Long id, Product product);

    Product getProductById(Long id);

    List<String> findAllProductNames();

    long getProductCount();

    List<LowStockProductResponse> getLowStockProducts();

    DashboardResponse getDashboardData();

    void deleteProduct(Long id);

    List<OutOfStockProductResponse> getOutOfStockProducts();

    List<Product> saveAllProducts(List<Product> products);

    Product findByNameContaining(String keyword);

//    String softDeleteProductByName(String name);
}
