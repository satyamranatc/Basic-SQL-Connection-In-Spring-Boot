package com.example.demo.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProductModel {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    Long id;

    private String name;
    private String description;
    private String image;
    private int price;
    private String category;

    // Default Constructor
    public ProductModel() {
    }

    // Parameterized Constructor
    public ProductModel(String name, String description, String image, int price, String category) {
        this.name = name;
        this.description = description;
       	this.image = image;
        this.price = price;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
