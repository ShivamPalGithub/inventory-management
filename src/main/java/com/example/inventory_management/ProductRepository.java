package com.example.inventory_management;

import com.example.inventory_management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ProductRepository  extends JpaRepository<Product, Long> {
    @Query("SELECT p.name FROM Product p")
    List<String> findAllProductNames();
    @Query("SELECT p FROM Product p WHERE p.quantity < 10")
    List<Product> findLowStockProducts();
    long countByQuantityLessThanAndQuantityGreaterThan(int lowStock, int outOfStock);
    long countByQuantity(int quantity);
    List<Product> findByQuantity(int quantity);
    Product findByNameContaining(String keyword);
//    Optional<Product> findByNameIgnoreCaseAndIsDeletedFalse(String name);
//    List<Product> findByIsDeletedFalse();

}
