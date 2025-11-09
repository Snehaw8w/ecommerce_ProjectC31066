package com.example.ecommerce.repository;

import com.example.ecommerce.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Products, Long> {

}