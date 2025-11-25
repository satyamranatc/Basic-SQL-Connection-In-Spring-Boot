package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Models.ProductModel;

public interface ProductRepo extends JpaRepository<ProductModel, Long> {
    
}

