package com.example.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Models.ProductModel;
import com.example.demo.Repository.ProductRepo;

@RestController
@CrossOrigin("*")
public class ProductController {


    @Autowired
    ProductRepo productRepo;


    @GetMapping("/api/products")
    public List<ProductModel> getProducts() {
        return productRepo.findAll();
    }

    @PostMapping("/api/products")
    public String addProduct(@RequestBody ProductModel product) {
        productRepo.save(product);
        return "Product Added";
    }

}
