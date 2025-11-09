package com.example.ecommerce.Service;

import com.example.ecommerce.entity.Products;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Fetch all products
    public List<Products> getAllProducts() {
        return productRepository.findAll();
    }

    // Fetch product by ID
    public Optional<Products> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Add or update product
    public Products saveProduct(Products product) {
        return productRepository.save(product);
    }

    // Delete product
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}