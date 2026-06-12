package com.example.inventory_management.service.impl;

import com.example.inventory_management.ProductRepository;
import com.example.inventory_management.entity.DashboardResponse;
import com.example.inventory_management.entity.LowStockProductResponse;
import com.example.inventory_management.entity.OutOfStockProductResponse;
import com.example.inventory_management.entity.Product;
import com.example.inventory_management.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductServiceImpl  implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product updateProduct(Long id, Product product) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        existingProduct.setName(product.getName());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setPrice(product.getPrice());

        return productRepository.save(existingProduct);
    }
    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public List<String> findAllProductNames() {
        return productRepository.findAllProductNames();
    }
    @Override
    public long getProductCount() {
        return productRepository.count();
    }
    @Override
    public List<LowStockProductResponse> getLowStockProducts() {

        return productRepository.findLowStockProducts()
                .stream()
                .map(product -> new LowStockProductResponse(
                        product.getName(),
                        product.getQuantity()))
                .toList();
    }
    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    @Override
    public DashboardResponse getDashboardData() {

        long totalProducts = productRepository.count();

        long lowStockProducts =
                productRepository.countByQuantityLessThanAndQuantityGreaterThan(10, 0);

        long outOfStockProducts =
                productRepository.countByQuantity(0);

        return new DashboardResponse(
                totalProducts,
                lowStockProducts,
                outOfStockProducts
        );
    }
    @Override
    public List<OutOfStockProductResponse> getOutOfStockProducts() {

        return productRepository.findByQuantity(0)
                .stream()
                .map(product -> new OutOfStockProductResponse(
                        product.getName(),
                        product.getQuantity()))
                .toList();
    }

    @Override
    public List<Product> saveAllProducts(List<Product> products) {
        return productRepository.saveAll(products);
    }

    @Override
    public Product findByNameContaining(String keyword){
        return productRepository.findByNameContaining(keyword);
    }
//   @Override
//    public String softDeleteProductByName(String name) {
//
//        Product product = productRepository
//                .findByNameIgnoreCaseAndIsDeletedFalse(name)
//                .orElseThrow(() ->
//                        new RuntimeException("Product not found: " + name));
//
//        product.setDeleted(true);
//
//        productRepository.save(product);
//
//        return "Product soft deleted successfully";
//    }
}
