package com.example.inventory_management.controller;

import com.example.inventory_management.entity.DashboardResponse;
import com.example.inventory_management.entity.LowStockProductResponse;
import com.example.inventory_management.entity.OutOfStockProductResponse;
import com.example.inventory_management.entity.Product;
import com.example.inventory_management.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product saveProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }

    @GetMapping("/search")
    public List<String> searchProducts() {
        return productService.findAllProductNames();
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @GetMapping("/count")
    public long getProductCount() {
        return productService.getProductCount();
    }
    @GetMapping("/low-stock")
    public List<LowStockProductResponse> getLowStockProducts() {
        return productService.getLowStockProducts();
    }
    @GetMapping("/dashboard")
    public DashboardResponse getDashboardData() {
        return productService.getDashboardData();
    }
    @GetMapping("/out-of-stock")
    public List<OutOfStockProductResponse> getOutOfStockProducts() {
        return productService.getOutOfStockProducts();
    }
    @PostMapping("/bulk")
    public List<Product> saveAllProducts(@RequestBody List<Product> products) {
        return productService.saveAllProducts(products);
    }
    @GetMapping("/search-by-name")
    public Product searchProductsByName(@RequestParam String name) {
        return productService.findByNameContaining(name);
    }
//    @PutMapping("/soft-delete")
//    public String softDeleteProductByName(@RequestParam String name) {
//        return productService.softDeleteProductByName(name);
//    }
}